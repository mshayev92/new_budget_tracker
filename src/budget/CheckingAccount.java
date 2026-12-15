package budget;

public class CheckingAccount extends Account {
	private double overdraftLimit;

	public CheckingAccount(String name, double balance, double overdraftLimit) {
		super(name, balance);
		this.overdraftLimit = overdraftLimit;
	}

	@Override
	public boolean withdraw(double amount) {
		if (getBalance() - amount < -overdraftLimit) {
			return false;
		}
		deposit(-amount);
		return true;
	}

	@Override
	public String getType() {
		return "CHECKING";
	}

	@Override
	public String toFileLine() {
		return super.toFileLine() + "|" + overdraftLimit;
	}
}
