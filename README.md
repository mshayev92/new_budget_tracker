# new_budget_tracker

## Overview

Budget Tracker is a Java Program for keeping track of personal money. You can add bank accounts, record income and expenses, and sort spending into categories and subcategories. The program totals each category, including its subcategories, and can compare spending against a limit. Everything is saved to a test file.

## Features

- Accounts: basic, checking
- Transactions: record income and expenses with a description, amount, date, category, and account.
- Categories: organize spending into categories and subcategories.
- Spending limits: set a limit on a category.
- Summary: prints the whole category tree with totals.
- Saving and loading: writes to budget.txt

## How to compile and run

Open the project in Eclipse with File > Open Projects from File System and select the new_budget_tracker folder. To run the program, right-click `Main.java` and choose Run As > Java Application. To run the tests, right-click the `test/budget` folder and choose Run As > JUnit Test. Eclipse compiles the code automatically, so there is no separate compile step. The program saves its data to `budget.txt` in the project folder, and the tests create two `test_*.txt` files there.

## Classes and Roles

| Class | Role |
|---|---|
| Reportable | Interface. Any item that can give a total and a text report implements it (e.g., Category). |
| Main | Program entry point. Creates a BudgetTracker, runs an example, and prints the summary. |
| BudgetTracker | Holds all accounts and the category tree. Records transactions and saves and loads everything from budget.txt. |
| Category | A spending group, such as "Food", which can hold subcategories like "Groceries". Implements Reportable. Totals spending recursively and checks spending limits. |
| Account | Base class for a bank account. |
| CheckingAccount | Extends Account. Lets the balance go below zero, down to an overdraft limit. |
| SavingsAccount | Extends Account. Stores an interest rate and can add interest to the balance. |
| Transaction | Base class for one money movement: description, amount, date, category and account. Rejects amounts of zero or less. |
| Income | Extends Transaction. Money coming in. |
| Expense | Extends Transaction. Money going out (signed amount negative). |

## Proposal

For my final project, I will build a Personal Budget Tracker. A user can record income and expenses, organize them into categories and subcategories, set spending limits, and view a summary of where their money went. Income and Expense will extend Transaction, CheckingAccount and SavingsAccount will extend Account, and a Reportable interface will define how items produce summaries. The program saves its data to a text file and uses a recursive method to total each category and its subcategories.

## Test Plan

Each test is one row. Public tests check that the main features work. Release tests check edge cases and errors.

### Public tests (`PublicTests.java`)

| # | Test | Input | Expected output | Actual result |
|---|---|---|---|---|
| 1 | `testExpenseAndIncomeSigns` | Expense of 12.00, income of 200.00 | Signed amounts are -12.00 and 200.00 | Pass |
| 2 | `testCheckingOverdraft` | Checking account with balance 50 and overdraft limit 25; withdraw 70 | Withdrawal succeeds; balance is -20 | Pass |
| 3 | `testSavingsInterest` | Savings account with balance 100 and rate 0.05; add interest | Balance is 105 | Pass |
| 4 | `testRecursiveTotal` | Cash account at 100; expense of 5 in `Food` and 4 in `Food/Groceries` | `Food` total is 9; cash balance is 91 | Pass |
| 5 | `testSaveAndLoad` | Cash account at 100; expense of 10 in `Food`; save, then load into a new tracker | Loaded balance is 90; root total is 10 | Pass |

### Release tests (`ReleaseTests.java`)

| # | Test | Input | Expected output | Actual result |
|---|---|---|---|---|
| 6 | `testZeroAmountRejected` | Expense with amount 0 | `IllegalArgumentException` is thrown | Pass |
| 7 | `testUnknownAccount` | Expense of 10 on account "Missing" | `record()` returns false; no transactions saved | Pass |
| 8 | `testNotEnoughMoney` | Cash account at 20; expense of 25 | `record()` returns false; balance stays 20 | Pass |
| 9 | `testLimit` | Category `Fun` with limit 20; income of 500, then expense of 20, then expense of 1 | Not over limit at 20; over limit after the extra 1 | Pass |
| 10 | `testSaveAndLoadNestedCategory` | Category `Food/Fruit/Apples` with limit 15; save, then load | Loaded limit is 15 | Pass |
| 11 | `testLoadMissingFile` | Load a file that doesn't exist | `load()` returns false | Pass |

## Debugging Summary

### Nested categories unsaved

- **Bug:** `save()` wrote only the top-level categories. So Food/Groceries and its limits were left out.
- **Found:** during evaluation, bottom-level categories were left out.
- **Fix:** `saveCategories` now calls itself on each subcategory.

### `record()` returned too early

- **Bug:** a "return success;" inside the Expense branch ended the method before the expense was added to the transaction list or its category.
- **Found:** during testing.
- **Fix:** return early only when the withdrawal fails (`return false;`).

## Challenges and lessons learned

The biggest challenge was coordinating so many classes. The goal was to leave the complexity in the codebase so that `main()` would be as user-friendly as possible. Going top-down helped me keep track: I defined the main classes and worked down, and I took notes outside the repository on how all the pieces fit together so everything formed a cohesive whole. The time spent fitting everything together helped me appreciate the role of interfaces and the importance of keeping all the pieces organized, especially for people who aren't you and have to figure out how everything works, since I have already worked on projects in the past where the codebase might be used in the future by someone else.

## AI citation

In class, Elias permitted using AI with citations for the final project. I used a combination of Gemini and Claude Code to help write `load(String fileName)` in `BudgetTracker.java` and to write and implement the public and release tests. Because there are so many moving parts, I also used AI to help plan the project's skeleton.
