/*

---------- How it fits together ----------

   1. Create a BudgetTracker. It holds every account and the category tree.
   2. addAccount() each account.
   3. Get a Category with getOrCreateCategory("Food/Groceries"), which returns the category object.
   4. Create a Transaction (Expense or Income).
   5. record(t) finds the account, withdraws or deposits, and adds transaction to category.
   6. summary() prints the category tree with totals and limits.
   7. save(fileName) writes accounts, categories, and transactions to the file.
      load(fileName) reads them back into a new, empty tracker.
   
---------- BudgetTracker (the main object) ----------

   new BudgetTracker()
   
   addAccount(Account a)             adds an account
   findAccount(String name)          returns the Account or null
   
   getAccounts()                     ArrayList<Account>
   getOrCreateCategory(String path)  path like "Food/Groceries"; creates missing levels

   record(Transaction t)             returns boolean; false if account missing or expense exceeds balance
   summary()                         String: whole category tree with totals and limits
   
   save(String fileName)
   load(String fileName)

---------- Accounts ----------

   new Account(String name, double balance)
   new CheckingAccount(String name, double balance, double overdraftLimit)
   new SavingsAccount(String name, double balance, double interestRate)

   getName(), getBalance()           for listing accounts
   addInterest()                     SavingsAccount only

---------- Transactions ----------
   
   new Expense(String description, double amount, String date, Category category, String accountName)
   new Income(String description, double amount, String date, Category category, String accountName)

---------- Categories ----------

   setLimit(double limit)             sets a category's spending limit

---------- Exceptions to handle or declare ----------

   save() and load() throw FileNotFoundException

*/

package budget;

import java.io.FileNotFoundException;

public class Main {
	public static void main(String[] args) throws FileNotFoundException {
		BudgetTracker tracker = new BudgetTracker();
		tracker.addAccount(new CheckingAccount("Checking", 500, 100));
		SavingsAccount savings = new SavingsAccount("Savings", 1000, 0.02);
		tracker.addAccount(savings);

		Category groceries = tracker.getOrCreateCategory("Food/Groceries");
		groceries.setLimit(150);
		Category fun = tracker.getOrCreateCategory("Fun");
		fun.setLimit(30);
		Category pay = tracker.getOrCreateCategory("Pay");

		tracker.record(new Income("Paycheck", 300.00, "2026-12-01", pay, "Checking"));
		tracker.record(new Expense("Weekly shop", 42.50, "2026-12-01", groceries, "Checking"));
		tracker.record(new Expense("Lunch", 12.00, "2026-12-02", groceries, "Checking"));
		tracker.record(new Expense("Concert", 45.00, "2026-12-03", fun, "Checking"));
		savings.addInterest();

		System.out.println("Spending by category:");
		System.out.print(tracker.summary());
		tracker.save("budget.txt");

		// Load the saved file into a new tracker to show the data round-trips
		BudgetTracker loaded = new BudgetTracker();
		if (loaded.load("budget.txt")) {
			System.out.println("\nLoaded from budget.txt: " + loaded);
			for (Account a : loaded.getAccounts()) {
				System.out.println("  " + a);
			}
			for (Transaction t : loaded.getTransactions()) {
				System.out.println("  " + t);
			}
		} else {
			System.out.println("Could not load budget.txt");
		}
	}
}
