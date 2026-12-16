# Test Plan

Each test is one row. Public tests check that the main features work. Release tests check edge cases and errors.

## Public tests (`PublicTests.java`)

| # | Test | Input | Expected output | Actual result |
|---|---|---|---|---|
| 1 | `testExpenseAndIncomeSigns` | Expense of 12.00, income of 200.00 | Signed amounts are -12.00 and 200.00 | Pass |
| 2 | `testCheckingOverdraft` | Checking account with balance 50 and overdraft limit 25; withdraw 70 | Withdrawal succeeds; balance is -20 | Pass |
| 3 | `testSavingsInterest` | Savings account with balance 100 and rate 0.05; add interest | Balance is 105 | Pass |
| 4 | `testRecursiveTotal` | Cash account at 100; expense of 5 in `Food` and 4 in `Food/Groceries` | `Food` total is 9; cash balance is 91 | Pass |
| 5 | `testSaveAndLoad` | Cash account at 100; expense of 10 in `Food`; save, then load into a new tracker | Loaded balance is 90; root total is 10 | Pass |

## Release tests (`ReleaseTests.java`)

| # | Test | Input | Expected output | Actual result |
|---|---|---|---|---|
| 6 | `testZeroAmountRejected` | Expense with amount 0 | `IllegalArgumentException` is thrown | Pass |
| 7 | `testUnknownAccount` | Expense of 10 on account "Missing" | `record()` returns false; no transactions saved | Pass |
| 8 | `testNotEnoughMoney` | Cash account at 20; expense of 25 | `record()` returns false; balance stays 20 | Pass |
| 9 | `testLimit` | Category `Fun` with limit 20; income of 500, then expense of 20, then expense of 1 | Not over limit at 20; over limit after the extra 1 | Pass |
| 10 | `testSaveAndLoadNestedCategory` | Category `Food/Fruit/Apples` with limit 15; save, then load | Loaded limit is 15 | Pass |
| 11 | `testLoadMissingFile` | Load a file that doesn't exist | `load()` returns false | Pass |
