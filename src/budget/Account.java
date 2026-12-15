public class Account {
    private String name;
    private double balance;

    // Create account
    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Deposit amount
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw amount if greater than balance
    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // Account type
    public String getType() {
        return "ACCOUNT";
    }

    // File entry
    public String toFileLine() {
        return "ACCOUNT|" + getType() + "|" + name + "|" + balance;
    }

    // Name getter
    public String getName() {
        return name;
    }

    // Balance getter
    public double getBalance() {
        return balance;
    }

    // toString
    @Override
    public String toString() {
        return getType() + " account '" + name + "': $" + balance;
    }
}
