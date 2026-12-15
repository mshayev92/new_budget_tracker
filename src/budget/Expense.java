package budget;

public class Expense extends Transaction {
	
	// Expense constructor
	public Expense(String description, double amount, String date,
				   Category category, String accountName) {
		super(description, amount, date, category, accountName);
	}

	// Type getter
	@Override
	public String getType() {
		return "EXPENSE";
	}

	// Signed amount getter
	@Override
	public double getSignedAmount() {
		return -1 * getAmount();
	}
}
