# new_budget_tracker

## Overview

Budget Tracker is a Java program for keeping track of personal money. You can add bank accounts, record income and expenses, and sort spending into categories and subcategories. The program totals each category, including its subcategories, and can compare spending against a limit. Everything is saved to a text file.

## Features

- Accounts: basic, checking (with an overdraft limit) and savings (with interest).
- Transactions: record income and expenses with a description, amount, date, category, and account.
- Categories: organize spending into categories and subcategories.
- Spending limits: set a limit on a category.
- Summary: prints the whole category tree with totals.
- Saving and loading: writes to budget.txt

## How to compile and run

Open the project in Eclipse with File > Open Projects from File System and select the new_budget_tracker folder. To run the program, right-click `Main.java` and choose Run As > Java Application. To run the tests, right-click the `test/budget` folder and choose Run As > JUnit Test. Eclipse compiles the code automatically, so there is no separate compile step. The program saves its data to `budget.txt` in the project folder, and the tests create two `test_*.txt` files there.

To compile and run from a terminal instead (JDK 17 or newer), from the project folder:

```
javac -d bin src/budget/*.java
java -cp bin budget.Main
```

To run the tests from a terminal, download `junit-4.13.2.jar` and `hamcrest-core-1.3.jar` into the project folder, then:

```
javac -d bin -cp junit-4.13.2.jar src/budget/*.java test/budget/*.java
java -cp bin:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore budget.PublicTests budget.ReleaseTests
```

On Windows, use `;` instead of `:` in the `-cp` list.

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

## Challenges and lessons learned

The biggest challenge was coordinating so many classes. The goal was to leave the complexity in the codebase so that `main()` would be as user-friendly as possible. Going top-down helped me keep track: I defined the main classes and worked down, and I took notes outside the repository on how all the pieces fit together so everything formed a cohesive whole. The time spent fitting everything together helped me appreciate the role of interfaces and the importance of keeping all the pieces organized, especially for people who aren't you and have to figure out how everything works, since I have already worked on projects in the past where the codebase might be used in the future by someone else.

## AI citation

In class, Elias permitted using AI with citations for the final project. I used a combination of Gemini and Claude Code to help write `load(String fileName)` in `BudgetTracker.java` and to write and implement the public and release tests. Because there are so many moving parts, I also used AI to help plan the project's skeleton.

## Project documents

- [PROPOSAL.md](docs/PROPOSAL.md)
- [TEST_PLAN.md](docs/TEST_PLAN.md)
- [DEBUGGING.md](docs/DEBUGGING.md)
