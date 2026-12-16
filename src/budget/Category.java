package budget;

import java.util.ArrayList;

public class Category implements Reportable {
	private String name;
	private Category parent;
	private ArrayList<Category> subcategories;
	private ArrayList<Transaction> transactions;
	private double limit;

	// Initializes category with name and parent and registers with parent if it exists
	public Category(String name, Category parent) {
		this.name = name;
		this.parent = parent;
		subcategories = new ArrayList<>();
		transactions = new ArrayList<>();

		if (parent != null) {
			parent.subcategories.add(this);
		}
	}

	// Adds transaction to category
	public void addTransaction(Transaction t) {
		transactions.add(t);
	}

	// Recursively calculates total expenses in category and subcategories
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

	// Checks whether spending limit exceeded (if any)
	public boolean isOverLimit() {
		if (limit > 0 && getTotal() > limit) {
			return true;
		}
		return false;
	}

	// Recursively builds report with total spending, budget limits, and subcategories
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

	// Recursively constructs full path from root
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

	// Searches subcategories for match
	public Category findChild(String childName) {
		for (Category sub : subcategories) {
			if (sub.getName().equalsIgnoreCase(childName)) {
				return sub;
			}
		}
		return null;
	}

	// Getter for name
	public String getName() {
		return name;
	}

	// Getter for subcategories
	public ArrayList<Category> getSubcategories() {
		return subcategories;
	}

	// Getter for limit
	public double getLimit() {
		return limit;
	}

	// Setter for limit
	public void setLimit(double limit) {
		this.limit = limit;
	}

	// Returns summary with name and total spending
	@Override
	public String toString() {
		return name + " (total $" + getTotal() + ")";
	}
}
