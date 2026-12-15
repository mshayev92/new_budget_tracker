package budget;

import java.util.ArrayList;

public class Category implements Reportable {
	private String name;
	private Category parent;
	private ArrayList<Category> subcategories;
	private ArrayList<Transaction> transactions;
	private double limit;

	public Category(String name, Category parent) {
		this.name = name;
		this.parent = parent;
		subcategories = new ArrayList<>();
		transactions = new ArrayList<>();

		if (parent != null) {
			parent.subcategories.add(this);
		}
	}

	public void addTransaction(Transaction t) {
		transactions.add(t);
	}

	@Override
	public double getTotal() {
		double total = 0;
		
		for (Transaction t : transactions) {
			if (t instanceof Expense) {
				total += t.getAmount();
			}
		}
		for (Category sub : subcategories) {
			total += sub.getTotal();
		}

		return total;
	}

	public boolean isOverLimit() {
		if (limit > 0 && getTotal() > limit) {
			return true;
		}
		return false;
	}

	@Override
	public String report(String indent) {
		String report = indent + name + ": $" + getTotal();
			
		if (limit > 0) {
			report += " (limit $" + limit;
			if (isOverLimit()) {
				report += ", OVER LIMIT";
			}
			report += ")";
		}

		report += "\n";

		for (Category sub : subcategories) {
			report += sub.report(indent + "  ");
		}

		return report;
	}

	public String getPath() {
		if (parent == null) {
			return "";
		}

		String parentPath = parent.getPath();

		if (parentPath.equals("")) {
			return name;
		}

		return parentPath + "/" + name;
	}

	public Category findChild(String childName) {
		for (Category sub : subcategories) {
			if (sub.getName().equalsIgnoreCase(childName)) {
				return sub;
			}
		}
		return null;
	}

	public String getName() {
		return name;
	}

	public ArrayList<Category> getSubcategories() {
		return subcategories;
	}

	public double getLimit() {
		return limit;
	}

	public void setLimit(double limit) {
		this.limit = limit;
	}

	@Override
	public String toString() {
		return name + " (total $" + getTotal() + ")";
	}
}
