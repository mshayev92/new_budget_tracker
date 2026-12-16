package budget;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Test;

public class ReleaseTests {

	@Test
	public void testZeroAmountRejected() {
		boolean rejected = false;
		try {
			new Expense("Nothing", 0.0, "2026-12-01", null, "Cash");
		} catch (IllegalArgumentException e) {
			rejected = true;
		}
		assertTrue(rejected);
	}

	@Test
	public void testUnknownAccount() {
		BudgetTracker tracker = new BudgetTracker();

		assertFalse(tracker.record(new Expense("Lunch", 10.0, "2026-12-01", null, "Missing")));
		assertEquals(0, tracker.getTransactions().size());
	}

	@Test
	public void testNotEnoughMoney() {
		BudgetTracker tracker = new BudgetTracker();
		tracker.addAccount(new Account("Cash", 20.0));

		assertFalse(tracker.record(new Expense("Dinner", 25.0, "2026-12-01", null, "Cash")));
		assertEquals(20.0, tracker.findAccount("Cash").getBalance(), 0.001);
	}

	@Test
	public void testLimit() {
		BudgetTracker tracker = new BudgetTracker();
		tracker.addAccount(new Account("Cash", 100.0));
		Category fun = tracker.getOrCreateCategory("Fun");
		fun.setLimit(20.0);

		// Income does not count, and spending exactly the limit is allowed
		tracker.record(new Income("Prize", 500.0, "2026-12-01", fun, "Cash"));
		tracker.record(new Expense("Game", 20.0, "2026-12-02", fun, "Cash"));
		assertFalse(fun.isOverLimit());

		tracker.record(new Expense("Snack", 1.0, "2026-12-03", fun, "Cash"));
		assertTrue(fun.isOverLimit());
	}

	@Test
	public void testSaveAndLoadNestedCategory() throws FileNotFoundException {
		BudgetTracker tracker = new BudgetTracker();
		tracker.getOrCreateCategory("Food/Fruit/Apples").setLimit(15.0);
		tracker.save("test_release.txt");

		BudgetTracker loaded = new BudgetTracker();
		assertTrue(loaded.load("test_release.txt"));

		assertEquals(15.0, loaded.getOrCreateCategory("Food/Fruit/Apples").getLimit(), 0.001);
	}

	@Test
	public void testLoadMissingFile() throws FileNotFoundException {
		BudgetTracker tracker = new BudgetTracker();

		assertFalse(tracker.load("no_such_file.txt"));
	}
}
