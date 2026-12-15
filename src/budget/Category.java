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

	public void addTransaction(Transaction transaction) {
		transactions.add(transaction);
	}

	@Override
	public double getTotal() {
		
	}

	public boolean isOverLimit() {
		if (limit > 0 && getTotal > limit) {
			return true;
		}
		return false;
	}

	@Override
	public String report(String indent) {

	}

	public String getPath() {

	}

	public Category findChild(String childName) {
		for (Category subcategory : subcategories) {
			if (subcategory.getName.equalsIgnoreCase(childName)) {
				return subcategory;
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
