
# Budgeting App

## Application Overview

This application is a personal budgeting app developed
using Java and JavaFX. It allows users to track monthly
income and expenses, categorize transactions, and
calculate their remaining balance.

## Current Features

- Select a month and initialize a budget.
- Add income and expense transactions.
- Categorize transactions.
- Calculate monthly income, expenses, and balance.
- Clear all transactions.
- Validate transaction inputs.

## Business Logic Features

- Add, update, and remove transactions.
- Calculate daily and monthly category expenses.
- Set category spending limits.
- Detect negative balances and exceeded spending limits.
- Validate dates and monetary amounts.

Some business logic features are not yet available
through the graphical user interface.

## Requirements

- JDK 25
- Compatible JavaFX SDK
- Visual Studio Code or Eclipse

## Running the Application in VS Code

1. Install the Extension Pack for Java.
2. Install or locate your JavaFX SDK.
3. Update the JavaFX library path in
   .vscode/settings.json.
4. Update the JavaFX module path in
   .vscode/launch.json.
5. Open Run and Debug.
6. Select Run Budgeting App and run the application.

## Project Structure

- Category.java: Transaction categories.
- Trans.java: Transaction information.
- BudgetLim.java: Category spending limits.
- Budget.java: Budget management and calculations.
- Dashboard.java: JavaFX user interface.
- TestBudget.java: Business logic testing.

## Current Limitations

- Transactions are not permanently saved.
- Spending limits are not integrated into the GUI.
- Switching or restarting a month resets its budget.
- Some validation errors are not displayed in the GUI.

## Team Responsibilities

Person 1:
Budget logic, transactions, categories,
spending limits, and calculations.

Person 2:
Dashboard and graphical user interface.

## Project Status

Initial prototype for peer testing.
