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
   
   getAccounts()                     ArrayList<Accounts>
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

		Category groceries = tracker.getOrCreateCategory("Food/Groceries");
		groceries.setLimit(150);
		
		tracker.record(new Expense("Weekly shop", 42.50, "2026-12-01", groceries, "Checking"));
		tracker.record(new Expense("Lunch", 12.00, "2026-12-02", groceries, "Checking"));

		System.out.print(tracker.summary());
		tracker.save("budget.txt");
	}
}
