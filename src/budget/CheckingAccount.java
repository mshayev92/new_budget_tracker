package budget;

public class CheckingAccount extends Account {
	private double overdraftLimit;

	// Creates account
	public CheckingAccount(String name, double balance, double overdraftLimit) {
		super(name, balance);
		this.overdraftLimit = overdraftLimit;
	}

	// Accepts withdraw if within overdraft limit
	@Override
	public boolean withdraw(double amount) {
		if (getBalance() - amount < -overdraftLimit) {
			return false;
		}
		deposit(-amount);
		return true;
	}

	// Type getter
	@Override
	public String getType() {
		return "CHECKING";
	}

	// File entry
	@Override
	public String toFileLine() {
		return super.toFileLine() + "|" + overdraftLimit;
	}
}
