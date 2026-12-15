public class Account {
    private String name;
    private double balance;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
    
    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getType() {
        return "ACCOUNT";
    }

    public String toFileLine() {
        return "ACCOUNT|" + getType() + "|" + name + "|" + balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }
    
    @Override
    public String toString() {
        return getType() + " account '" + name + "': $" + balance;
    }
}
