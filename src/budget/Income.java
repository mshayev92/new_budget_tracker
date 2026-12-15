package budget;

public class Income extends Transaction {

	// Transaction constructor
	public Income(String description, double amount, String date,
				  Category category, String accountName) {
		super(description, amount, date, category, accountName);
	}

	// Type getter
	@Override
	public String getType() {
		return "INCOME";
	}

	// Signed amount getter
	@Override
	public double getSignedAmount() {
		return getAmount();
	}
}
