package budget;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class BudgetTracker {
	private Category root;
	private ArrayList<Account> accounts;
	private ArrayList<Transaction> transactions;

	// Initializes new BudgetTracker
	public BudgetTracker() {
		root = new Category("All", null);
		accounts = new ArrayList<>();
		transactions = new ArrayList<>();
	}

	// Returns the root category
	public Category getRoot() {
		return root;
	}

	// Returns list of all tracked accounts
	public ArrayList<Account> getAccounts() {
		return accounts;
	}

	// Returns list of all recorded transactions
	public ArrayList<Transaction> getTransactions() {
		return transactions;
	}

	// Adds a new account to the tracker
	public void addAccount(Account a) {
		accounts.add(a);
	}

	// Searches for account, null if not found
	public Account findAccount(String name) {
		for (Account a : accounts) {
			if (a.getName().equalsIgnoreCase(name)) {
				return a;
			}
		}
		return null;
	}

	// Navigates path from route, creates any missing subcategories
	public Category getOrCreateCategory(String path) {
		if (path.isEmpty()) {
        	return root;
    	}

	    String[] parts = path.split("/");
	    Category current = root;
	
	    for (String p : parts) {
	        Category child = current.findChild(p);
	        if (child == null) {
	            child = new Category(p, current);
	        }
	        current = child;
	    }
	
	    return current;
	}

	// Processes transaaction by updating account balance and logging it
	public boolean record(Transaction t) {
		Account acc = findAccount(t.getAccountName());
		if (acc == null) {
			return false;
		}

		if (t instanceof Expense) {
			if (!acc.withdraw(t.getAmount())) {
				return false;
			}
		}
		if (t instanceof Income) {
			acc.deposit(t.getAmount());
		}

		transactions.add(t);
		if (t.getCategory() != null) {
			t.getCategory().addTransaction(t);
		}
		return true;
	}

	// Generates formatted spending report from route
	public String summary() {
		return root.report("");
	}

	// Returns overview of accounts, transactions, and spending
	@Override
	public String toString() {
		return "BudgetTracker: " + accounts.size() + " accounts, "
				+ transactions.size() + " transactions, total spending $" + root.getTotal();
	}

	// Recursively writes subcategories and their budget limits to output
	private void saveCategories(Category current, PrintWriter out) {
	    for (Category sub : current.getSubcategories()) {
	        out.println("CATEGORY|" + sub.getPath() + "|" + sub.getLimit());
			saveCategories(sub, out);
		}
	}

	// Saves all accounts, categories, and transactions to file
	public void save(String fileName) throws FileNotFoundException {
		PrintWriter out = new PrintWriter(fileName);
		
	    for (Account acc : accounts) {
	        out.println(acc.toFileLine());
	    }
	
	    saveCategories(root, out);
	
	    for (Transaction t : transactions) {
	        out.println(t.toFileLine());
	    }
	
	    out.close();
	}

	// Clears current data and loads accounts, categories, and transactions from file
	public boolean load(String fileName) throws FileNotFoundException {
		File file = new File(fileName);
		if (!file.exists()) {
			return false;
		}
	
		accounts.clear();
		transactions.clear();
		root = new Category("All", null);
	
		Scanner in = new Scanner(file);
		while (in.hasNextLine()) {
			String line = in.nextLine().trim();
			if (line.isEmpty()) {
				continue;
			}
	
			String[] parts = line.split("\\|");
			String tag = parts[0];
	
			if (tag.equals("ACCOUNT")) {
				String type = parts[1];
				String name = parts[2];
				double balance = Double.parseDouble(parts[3]);
				if (type.equals("CHECKING")) {
					double overdraftLimit = Double.parseDouble(parts[4]);
					accounts.add(new CheckingAccount(name, balance, overdraftLimit));
				} else if (type.equals("SAVINGS")) {
					double interestRate = Double.parseDouble(parts[4]);
					accounts.add(new SavingsAccount(name, balance, interestRate));
				} else {
					accounts.add(new Account(name, balance));
				}
			} else if (tag.equals("CATEGORY")) {
				Category cat = getOrCreateCategory(parts[1]);
				cat.setLimit(Double.parseDouble(parts[2]));
			} else if (tag.equals("EXPENSE")) {
				double amount = Double.parseDouble(parts[2]);
				Category cat = parts[4].isEmpty() ? null : getOrCreateCategory(parts[4]);
				Transaction t = new Expense(parts[1], amount, parts[3], cat, parts[5]);
				transactions.add(t);
				if (cat != null) {
					cat.addTransaction(t);
				}
			} else if (tag.equals("INCOME")) {
				double amount = Double.parseDouble(parts[2]);
				Category cat = parts[4].isEmpty() ? null : getOrCreateCategory(parts[4]);
				Transaction t = new Income(parts[1], amount, parts[3], cat, parts[5]);
				transactions.add(t);
				if (cat != null) {
					cat.addTransaction(t);
				}
			}
		}
	
		in.close();
		return true;
	}
}
