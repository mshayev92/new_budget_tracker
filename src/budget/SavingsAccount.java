package budget;

public class SavingsAccount extends Account {

	private double interestRate;

	public SavingsAccount(String name, double balance, double interestRate) {
		super(name, balance);
		this.interestRate = interestRate;
	}

	public void addInterest() {
		deposit(getBalance() * interestRate);
	}

	@Override
	public String getType() {
		return "SAVINGS";
	}

	@Override
	public String toFileLine() {
		return (super.toFileLine()) + "|" + interestRate;

}
