package budget;

public class Transaction {
	private String description;
	private double amount;
	private String date;
	private Category category;
	private String accountName;

	// Transsaction constuctor, throws exception if amount invalid
	public Transaction(String description, double amount, String date,
				       Category category, String accountName) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		this.description = description;
		this.amount = amount;
		this.date = date;
		this.category = category;
		this.accountName = accountName;
	}

	// Signed amount getter
	public double getSignedAmount() {
		return amount;
	}

	// Type getter
	public String getType() {
		return "TRANSACTION";
	}

	// Description getter
	public String getDescription() {
		return description;
	}

	// Amount getter
	public double getAmount() {
		return amount;
	}

	// Date getter
	public String getDate() {
		return date;
	}

	// Category getter
	public Category getCategory() {
		return category;
	}

	// Account name getter
	public String getAccountName() {
		return accountName;
	}

	// File entry: TYPE|description|amount|date|category path|account name
	public String toFileLine() {
		String categoryPath = (category == null) ? "" : category.getPath();
		return getType() + "|" + description + "|" + amount + "|" + date + "|" +
			   categoryPath + "|" + accountName;
	}

	// toString
	@Override
	public String toString() {
		return date + " " + getType() + " " + description + " $" + amount;
	}
}
