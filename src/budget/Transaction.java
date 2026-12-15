package budget;

public class Transaction {
	private String description;
	private double amount;
	private String date;
	private Category category;
	private String accountName;

	public Transaction(String description, double amount, String date,
				       Category category, String accountName) {
		this.description = description;
		this.amount = amount;
		this.date = date;
		this.category = category;
		this.accountName = accountName;
	}

	public double getSignedAmount() {
		return amount;
	}

	public String getType() {
		return "TRANSACTION";
	}

	public String getDescription() {
		return description;
	}

	public double getAmount() {
		return amount;
	}

	public String getDate() {
		return dte;
	}

	public Category getCategory() {
		return category;
	}

	public String getAccountName() {
		return accountName;
	}

	@Override
	public Stirng toString() {
		return data + " " + getType() + " " + description + " $" + amount;
	}
}
