package budget;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class BudgetTracker {
	private Category root;
	private ArrayList<Account> accounts;
	private ArrayList<Transaction> transactions;

	public BudgetTracker() {
		root = new Category("All", null);
		accounts = new ArrayList<>();
		transactions = new ArrayList<>();
	}

	public Category getRoot() {
		return root;
	}

	public ArrayList<Account> getAccounts() {
		return accounts;
	}

	public ArrayList<Transaction> getTransactions() {
		return transactions;
	}

	public void addAccount(Account a) {
		accounts.add(a);
	}

	public Account findAccount(String name) {
		for (Account a : accounts) {
			if (a.getName().equalsIgnoreCase(name)) {
				return a;
			}
		}
		return null;
	}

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

	public String summary() {
		return root.report("");
	}

	private void saveCategories(Category current, PrintWriter out) {
	    for (Category sub : current.getSubcategories()) {
	        out.println("CATEGORY|" + sub.getPath() + "|" + sub.getLimit());
		}
	}
	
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
	                accounts.add(new Checking(name, balance));
	            } else if (type.equals("SAVINGS")) {
	                accounts.add(new Savings(name, balance));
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
