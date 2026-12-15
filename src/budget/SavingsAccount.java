package budget;

public class SavingsAccount extends Account {

	private double interestRate;

	// Create savings account
	public SavingsAccount(String name, double balance, double interestRate) {
		super(name, balance);
		this.interestRate = interestRate;
	}

	// Add interest to balance
	public void addInterest() {
		deposit(getBalance() * interestRate);
	}

	// Type getter
	@Override
	public String getType() {
		return "SAVINGS";
	}

	// File entry adds interest rate
	@Override
	public String toFileLine() {
		return super.toFileLine() + "|" + interestRate;
	}
}
