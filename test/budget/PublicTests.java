package budget;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

public class PublicTests {

	@Test
	public void testExpenseAndIncomeSigns() {
		Expense expense = new Expense("Lunch", 12.0, "2026-12-01", null, "Cash");
		Income income = new Income("Pay", 200.0, "2026-12-01", null, "Cash");

		assertEquals(-12.0, expense.getSignedAmount(), 0.001);
		assertEquals(200.0, income.getSignedAmount(), 0.001);
	}

	@Test
	public void testCheckingOverdraft() {
		CheckingAccount checking = new CheckingAccount("Checking", 50.0, 25.0);

		assertTrue(checking.withdraw(70.0));
		assertEquals(-20.0, checking.getBalance(), 0.001);
	}

	@Test
	public void testSavingsInterest() {
		SavingsAccount savings = new SavingsAccount("Savings", 100.0, 0.05);

		savings.addInterest();

		assertEquals(105.0, savings.getBalance(), 0.001);
	}

	@Test
	public void testRecursiveTotal() {
		BudgetTracker tracker = new BudgetTracker();
		tracker.addAccount(new Account("Cash", 100.0));
		Category food = tracker.getOrCreateCategory("Food");
		Category groceries = tracker.getOrCreateCategory("Food/Groceries");

		tracker.record(new Expense("Snack", 5.0, "2026-12-01", food, "Cash"));
		tracker.record(new Expense("Milk", 4.0, "2026-12-02", groceries, "Cash"));

		assertEquals(9.0, food.getTotal(), 0.001);
		assertEquals(91.0, tracker.findAccount("Cash").getBalance(), 0.001);
	}

	@Test
	public void testSaveAndLoad() throws FileNotFoundException {
		BudgetTracker tracker = new BudgetTracker();
		tracker.addAccount(new Account("Cash", 100.0));
		Category food = tracker.getOrCreateCategory("Food");
		tracker.record(new Expense("Lunch", 10.0, "2026-12-01", food, "Cash"));
		tracker.save("test_public.txt");

		BudgetTracker loaded = new BudgetTracker();
		assertTrue(loaded.load("test_public.txt"));

		assertEquals(90.0, loaded.findAccount("Cash").getBalance(), 0.001);
		assertEquals(10.0, loaded.getRoot().getTotal(), 0.001);
	}
}
