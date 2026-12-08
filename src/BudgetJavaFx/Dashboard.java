package BudgetJavaFx;

import java.util.HashMap;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Modality;
import java.time.YearMonth;
import java.util.List;

<<<<<<< Updated upstream
/**
 * JavaFX interface for managing monthly budgets, transactions, and spending
 * limits.
 * Budget and its related classes handle the underlying business logic.
 */
public class Dashboard extends Application {
    // Currently loaded budget and its corresponding month.
    private Budget budget;
    private YearMonth activeMonth;
    // Retains monthly budgets in memory while the application is running.
    private HashMap<YearMonth, Budget> monthlyBudgets = new HashMap<>();
    // Main dashboard controls.
=======
/* Interface for managing the monthly budgets*/

public class Dashboard extends Application {

    // Create budget
    private Budget budget;

    // Make List of Limits
    ArrayList<BudgetLim> budgetLimits = new ArrayList<>();

    // Main Dashboard Controls
>>>>>>> Stashed changes
    private ComboBox<String> monthBox;
    private TextArea taContents;
    private Label lblIncome;
    private Label lblExpenses;
    private Label lblBalance;
    private Label lblStatus;
<<<<<<< Updated upstream
    // Fixed budget year for the current version.
    private int year = 2026;

    /**
     * Builds the main dashboard and registers its button event handlers.
     *
     * @param primaryStage the main application window
     */
    @Override
    public void start(Stage primaryStage) {
        // Month selection and Start button.
=======

    // Calendar declarations
    private int year = 2026;
    private int daysInMonth;

    /* Start for Primary user interface */
    @Override
    public void start(Stage primaryStage) {

        // Month Sections
>>>>>>> Stashed changes
        monthBox = new ComboBox<>();
        monthBox.getItems().addAll(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December");
        Button btStart = new Button("Start");
        HBox dateSelection = new HBox(10, new Label("Month:"), monthBox, btStart);

<<<<<<< Updated upstream
        // Transaction and category controls.
=======
        // Transaction and Category Controls
>>>>>>> Stashed changes
        Button btCategory = new Button("Add Category");
        Button btIncome = new Button("Income");
        Button btExpense = new Button("Expense");
        btCategory.setOnAction(event -> category());
        btIncome.setOnAction(
                event -> openTransactionWindow(true));

        btExpense.setOnAction(
                event -> openTransactionWindow(false));

        HBox button = new HBox(10, btCategory, btIncome, btExpense);
<<<<<<< Updated upstream
=======

        // Clear Budget
>>>>>>> Stashed changes
        Button btClear = new Button("Clear Transactions");
        btClear.setOnAction(event -> clearTransactions());
        HBox buttons = new HBox(10, btClear);

<<<<<<< Updated upstream
        // Read-only transaction display and monthly totals.
=======
        // Make TextFeilds
        tfDay = new TextField();
        tfCategory = new TextField();
        tfIncome = new TextField();
        tfExpense = new TextField();

        // Create REad Only Text Areas for Transations
>>>>>>> Stashed changes
        taContents = new TextArea();
        taContents.setEditable(false);
        taContents.setPrefRowCount(12);
        taContents.setStyle("-fx-font-family: 'Consolas', monospace;");
        lblIncome = new Label("Income: $0.00");
        lblExpenses = new Label("Expenses: $0.00");
        lblBalance = new Label("Balance: $0.00");

<<<<<<< Updated upstream
=======
        // Create Read only Text area for Limits
        taLimits = new TextArea();
        taLimits.setEditable(false);
        taLimits.setPrefRowCount(5);
        taLimits.setStyle("-fx-font-family: 'Consolas', monospace;");

        // Display totals
>>>>>>> Stashed changes
        HBox totals = new HBox(20, lblIncome, lblExpenses, lblBalance);
        lblStatus = new Label("Select a month and click Start.");

        // Clearing transactions is unavailable until a budget is loaded.
        btClear.setDisable(true);
<<<<<<< Updated upstream
        btStart.setOnAction(event -> startBudget(btClear));
        // Assemble the main layout.
        VBox root = new VBox(12, dateSelection, lblStatus, button, buttons, new Label("Transactions:"), taContents,
                totals);
=======
        btCategory.setDisable(true);
        btIncome.setDisable(true);
        btExpense.setDisable(true);
        btStart.setOnAction(event -> startBudget(btClear, btCategory, btIncome, btExpense, btStart));

        // Assemble Layout
        VBox root = new VBox(12, dateSelection, lblStatus, button, buttons,
                new Label("Transactions:"), taContents, totals,
                new Label("Budget Limits:"), taLimits);
>>>>>>> Stashed changes
        root.setPadding(new Insets(18));

        primaryStage.setTitle("Budget Dashboard");
        primaryStage.setScene(new Scene(root, 700, 650));
        primaryStage.show();
    }

<<<<<<< Updated upstream
    /**
     * Loads an existing monthly budget or creates one for the selected month.
     *
     * @param btClear the button enabled after a budget is loaded
     */
    private void startBudget(Button btClear) {

        if (monthBox.getValue() == null) {
            showError(
                    "No Month Selected",
                    "Please select a month before clicking Start.");
            return;
        }

        int month = monthBox.getSelectionModel()
                .getSelectedIndex() + 1;

=======
    // Action after picking month
    private void startBudget(Button btClear, Button btCategory,
            Button btIncome, Button btExpense, Button btStart) {
        // Check if Month is selected
        if (monthBox.getValue() == null) {
            throw new IllegalArgumentException("No Month Selected");
        }

        // Get Month Length from Selection and refresh display
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;
>>>>>>> Stashed changes
        YearMonth selectedMonth = YearMonth.of(year, month);

        // Reuse the saved Budget object instead of resetting its transactions.
        if (monthlyBudgets.containsKey(selectedMonth)) {

<<<<<<< Updated upstream
            budget = monthlyBudgets.get(selectedMonth);

            lblStatus.setText(
                    "Budget loaded for " + monthBox.getValue()
                            + " " + year + ".");

        } else {

            // Create a budget only when the selected month has not been opened.
            Budget newBudget = new Budget(month, year);

            // Copy existing category limits so new months use the same settings.
            if (budget != null) {
                for (BudgetLim lim : budget.getLimits()) {

                    newBudget.setSpendingLimit(
                            lim.getCategory(),
                            lim.getLimit());
                }
            }

            monthlyBudgets.put(selectedMonth, newBudget);

            budget = newBudget;

            lblStatus.setText(
                    "Budget started for " + monthBox.getValue()
                            + " " + year + ".");
=======
        // Update Status
        lblStatus.setText("Budget started for " + monthBox.getValue() + " (" + daysInMonth + " days).");
    }

    // Add Transation to Display
    private void addTransaction() {
        // Get Feilds
        int day = Integer.parseInt(tfDay.getText().trim());
        String category = tfCategory.getText().trim();
        boolean isIncome = !tfIncome.getText().isEmpty();
        String amountText;

        // Get correct Feilds
        if (isIncome) {
            amountText = tfIncome.getText();
        } else {
            amountText = tfExpense.getText();
>>>>>>> Stashed changes
        }

        // Update the active month before refreshing the dashboard.
        activeMonth = selectedMonth;

        refreshDisplay();

        btClear.setDisable(false);
    }

    /**
     * Validates the form input and submits a transaction to the budget.
     *
     * @param dayText      the day entered by the user
     * @param categoryName the selected category name
     * @param amountText   the monetary amount entered by the user
     * @param isIncome     true for income, false for expense
     * @return true if the transaction was saved; false if validation failed
     */
    private boolean addTransaction(
            String dayText,
            String categoryName,
            String amountText,
            boolean isIncome) {

        if (!validateActiveBudget()) {
            return false;
        }

        // Validate the day format.
        int day;

        try {
            day = Integer.parseInt(dayText.trim());

        } catch (NumberFormatException ex) {
            showError(
                    "Invalid Date Format",
                    "Please enter a whole number for the day, such as 15.");
            return false;
        }

        // Check the valid day range for the active month.
        if (day < 1 || day > budget.getDaysInMonth()) {
            showError(
                    "Invalid Date",
                    "Please enter a day between 1 and "
                            + budget.getDaysInMonth() + ".");
            return false;
        }

        // Ensure a category has been selected.
        if (categoryName == null ||
                categoryName.trim().isEmpty()) {

            showError(
                    "Missing Category",
                    "Please select a category.");
            return false;
        }

        // Reject an empty amount before attempting to parse it.
        if (amountText.trim().isEmpty()) {
            showError(
                    "Missing Amount",
                    "Please enter a transaction amount.");
            return false;
        }

        double amount;

        try {
            // Convert the input text to a numeric amount.
            amount = Double.parseDouble(amountText.trim());

        } catch (NumberFormatException ex) {
            showError(
                    "Invalid Amount Format",
                    "Please enter a valid monetary amount, such as 25.50.");
            return false;
        }

        // Let the backend validate and store the transaction.
        Category transactionCategory;

        try {
            transactionCategory = new Category(categoryName);

            Trans transaction = new Trans(
                    day,
                    amount,
                    transactionCategory,
                    isIncome);

            budget.addTrans(transaction);

        } catch (IllegalArgumentException ex) {
            showError(
                    "Transaction Error",
                    ex.getMessage());
            return false;
        }

        refreshDisplay();

        lblStatus.setText("Transaction added successfully.");

        // Warnings do not reject a successfully saved expense.
        if (!isIncome) {
            checkNegativeBalance();
            checkSpendingLimit(transactionCategory);
        }

        return true;
    }

    /**
     * Refreshes transactions, spending limits, totals, and balance styling
     * using the currently loaded Budget object.
     */
    private void refreshDisplay() {

<<<<<<< Updated upstream
=======
        // Check if Budget is null
>>>>>>> Stashed changes
        if (budget == null) {
            return;
        }
        // Build the transaction table and identify the active month.
        StringBuilder output = new StringBuilder();
        output.append("BUDGET MONTH: ")
                .append(activeMonth)
                .append("\n\n");
        output.append(String.format("%-5s %-16s %12s %12s%n",
                "Day", "Category", "Income", "Expense"));
        output.append(
                "--------------------------------------------------------------------------\n");
<<<<<<< Updated upstream
=======

        // Add Transations to list
>>>>>>> Stashed changes
        List<Trans> transactions = budget.getTransactions();
        for (Trans t : transactions) {
            output.append(String.format(
                    "%-5d %-16s %12.2f %12.2f%n",
                    t.getDay(),
                    t.getCategory().getName(),
                    t.getIncome(),
                    t.getExpense()));
        }
<<<<<<< Updated upstream
        // Retrieve category spending and remaining limits from the backend.
        output.append("\nSPENDING LIMITS:\n");

        for (BudgetLim lim : budget.getLimits()) {

            Category category = lim.getCategory();

            double spent = budget.getCatTotal(category);

            double remaining = budget.getRemainingLimit(category);

            output.append(String.format(
                    "%s: $%.2f / $%.2f%n",
                    category.getName(),
                    spent,
                    lim.getLimit()));

            if (budget.isOverLimit(category)) {

                output.append(String.format(
                        "WARNING: Over budget by $%.2f%n",
                        -remaining));

            } else {

                output.append(String.format(
                        "Remaining: $%.2f%n",
                        remaining));
            }

            output.append("\n");
        }
        // Update the display and monthly totals.
=======

        // Update Labels
>>>>>>> Stashed changes
        taContents.setText(output.toString());
        lblIncome.setText(String.format("Income: $%.2f", budget.getMonIncome()));
        lblExpenses.setText(String.format("Expenses: $%.2f", budget.getMonExpenses()));
        lblBalance.setText(String.format("Balance: $%.2f", budget.getMonBalance()));
<<<<<<< Updated upstream
        // Use red for a negative balance and green otherwise.
        if (budget.isNegativeBalance()) {
            lblBalance.setStyle(
                    "-fx-text-fill: red; -fx-font-weight: bold;");
        } else {
            lblBalance.setStyle(
                    "-fx-text-fill: green; -fx-font-weight: bold;");
        }
=======
    }

    // Refresh Limits Display
    private void refreshLimits(TextArea taLimits) {

        StringBuilder output = new StringBuilder();
        // Output spent of limits
        for (BudgetLim lim : budgetLimits) {
            double spent = 0;
            for (Trans t : budget.getTransactions()) {
                if (t.getCategory().getName().equalsIgnoreCase(lim.getCategory().getName())) {
                    spent += t.getExpense();
                }
            }
            output.append(String.format("%-20s $%.2f spent out of $%.2f limit%n",
                    lim.getCategory().getName(), spent, lim.getLimit()));
        }
        // Get Warnings if over Budget
        List<Trans> transactions = budget.getTransactions();
        output.append("\nBUDGET WARNINGS:\n");
        for (BudgetLim lim : budgetLimits) {
            double spent = 0;
            for (Trans t : transactions) {
                if (t.getCategory().getName().equalsIgnoreCase(lim.getCategory().getName())) {
                    spent += t.getExpense();
                }
            }
            if (spent > lim.getLimit()) {
                output.append(String.format("WARNING: %s is over budget by $%.2f%n", lim.getCategory().getName(),
                        spent - lim.getLimit()));
            }
        }

        taLimits.setText(output.toString());
>>>>>>> Stashed changes
    }

    /**
     * Clears transactions from the active month after user confirmation.
     * Category limits and other monthly budgets are retained.
     */
    private void clearTransactions() {
<<<<<<< Updated upstream
        if (!validateActiveBudget()) {
            return;
        }

        if (budget.getTransactions().isEmpty()) {
            showError(
                    "No Transactions",
                    "There are no transactions to clear.");
            return;
=======
        if (budget == null) {
            return;
        }
        budget.getTransactions().clear();
        budgetLimits.clear();
        refreshDisplay();
        refreshLimits(taLimits);
        lblStatus.setText("All transactions and Categories cleared.");
    }

    // Add Income Window
    private void Income() {
        Stage incomeStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        TextField categoryField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll(new Label("Day of the Month:"), dayField,
                new Label("Category:"), categoryField, new Label("Amount:"),
                amountField, saveButton);

        saveButton.setOnAction(event -> {
            int day;
            // Check Day for Valid
            try {
                day = Integer.parseInt(dayField.getText().trim());
            } catch (NumberFormatException ex) {
                lblStatus.setText("Enter a valid day.");
                return;
            }
            if (day < 1 || day > daysInMonth) {
                lblStatus.setText("Day must be between 1 and " + daysInMonth);
                return;
            }

            // Check category
            if (categoryField.getText().trim().isEmpty()) {
                lblStatus.setText("Enter a category.");
                return;
            }

            // Check amount
            double amount;
            try {
                amount = Double.parseDouble(amountField.getText().trim());
            } catch (NumberFormatException ex) {
                lblStatus.setText("Enter a valid amount.");
                return;
            }

            if (!Double.isFinite(amount) || amount <= 0) {
                lblStatus.setText("Amount must be greater than zero.");
                return;
            }

            // Send transaction if all checks pass
            tfDay.setText(dayField.getText());
            tfCategory.setText(categoryField.getText());
            tfIncome.setText(amountField.getText());
            tfExpense.clear();

            addTransaction();
            incomeStage.close();
        });

        incomeStage.setTitle("Add Income");
        incomeStage.setScene(new Scene(form, 300, 300));
        incomeStage.show();
    }

    // Add Expense Window
    private void Expense() {
        Stage expenseStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        ComboBox<String> categoryField = new ComboBox<>();

        // Create Drop down for Categories
        for (BudgetLim lim : budgetLimits) {
            categoryField.getItems().add(lim.getCategory().getName());
>>>>>>> Stashed changes
        }

        // Require confirmation before deleting transactions.
        boolean confirmed = showConfirmation(
                "Clear All Transactions?",
                "Are you sure you want to delete all transactions? "
                        + "This action cannot be undone.");

        if (!confirmed) {
            lblStatus.setText("Clear transactions cancelled.");
            return;
        }

        budget.clearTransactions();

        refreshDisplay();

        lblStatus.setText("All transactions cleared.");
    }

    /**
     * Displays a confirmation dialog before a destructive action.
     *
     * @param title   the dialog header
     * @param message the explanation shown to the user
     * @return true only when the user selects OK
     */
    private boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Confirmation");
        alert.setHeaderText(title);
        alert.setContentText(message);

        alert.getDialogPane().setPrefWidth(500);
        alert.getDialogPane().setMinHeight(
                javafx.scene.layout.Region.USE_PREF_SIZE);

        alert.setResizable(true);

        return alert.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    /**
     * Opens the shared transaction form for either income or expense.
     *
     * @param isIncome true to open the income form, false for the expense form
     */
    private void openTransactionWindow(boolean isIncome) {

        if (!validateActiveBudget()) {
            return;
        }

        // Prevent changes to the main dashboard while the form is open.
        Stage transactionStage = new Stage();

        transactionStage.initModality(
                Modality.APPLICATION_MODAL);

        String transactionType = isIncome ? "Income" : "Expense";

        VBox form = new VBox(10);
        form.setPadding(new Insets(15));

        // Create the input fields and provide format hints.
        TextField dayField = new TextField();
        TextField amountField = new TextField();

        dayField.setPromptText(
                "Enter day (1-" + budget.getDaysInMonth() + ")");

        amountField.setPromptText("e.g. 25.50");

        // Populate the category selector using the active budget.
        ComboBox<String> categoryField = new ComboBox<>();

        for (BudgetLim lim : budget.getLimits()) {
            categoryField.getItems().add(
                    lim.getCategory().getName());
        }

        categoryField.setPromptText("Select a category");

        Button saveButton = new Button("Save");

<<<<<<< Updated upstream
        form.getChildren().addAll(
                new Label("Day of the Month:"),
                dayField,
                new Label("Category:"),
                categoryField,
                new Label("Amount ($):"),
                amountField,
                saveButton);

        saveButton.setOnAction(event -> {
=======
        form.getChildren().addAll(new Label("Day of the Month:"), dayField, new Label("Category:"), categoryField,
                new Label("Amount:"), amountField, saveButton);

        saveButton.setOnAction(event -> {
            // Check day
            int day;
            try {
                day = Integer.parseInt(dayField.getText().trim());
            } catch (NumberFormatException ex) {
                lblStatus.setText("Enter a valid day.");
                return;
            }
            if (day < 1 || day > daysInMonth) {
                lblStatus.setText("Day must be between 1 and " + daysInMonth);
                return;
            }
>>>>>>> Stashed changes

            // Pass form data directly to the transaction handler.
            boolean success = addTransaction(
                    dayField.getText(),
                    categoryField.getValue(),
                    amountField.getText(),
                    isIncome);

<<<<<<< Updated upstream
            // Keep the form open when validation fails.
            if (success) {
                transactionStage.close();
            }
        });
=======
            // Check amount
            double amount;
            try {
                amount = Double.parseDouble(amountField.getText().trim());
            } catch (NumberFormatException ex) {
                lblStatus.setText("Enter a valid amount.");
                return;
            }
            if (!Double.isFinite(amount) || amount <= 0) {
                lblStatus.setText("Amount must be greater than zero.");
                return;
            }

            // Send Transation if all checks pass
            tfDay.setText(dayField.getText());
            tfCategory.setText(categoryField.getValue());
            tfExpense.setText(amountField.getText());
            tfIncome.clear();

            addTransaction();
            expenseStage.close();
        });
        expenseStage.setTitle("Add Expense");
        expenseStage.setScene(new Scene(form, 300, 300));
        expenseStage.show();
    }

    // Add Category Window
    private void category() {
        Stage categoryStage = new Stage();
        VBox form = new VBox(10);
>>>>>>> Stashed changes

        transactionStage.setTitle(
                "Add " + transactionType);

        transactionStage.setScene(
                new Scene(form, 300, 300));

        transactionStage.show();
    }

    /**
     * Opens the form for adding a category and its spending limit.
     * New category settings are applied to all monthly budgets currently in memory.
     */
    private void category() {
        if (!validateActiveBudget()) {
            return;
        }

        Stage categoryStage = new Stage();
        categoryStage.initModality(Modality.APPLICATION_MODAL);
        VBox form = new VBox(10);
        form.setPadding(new Insets(15));

        // Create the category name and spending limit input fields.
        TextField categoryField = new TextField();
        TextField limitField = new TextField();
        categoryField.setPromptText("e.g. Food");
        limitField.setPromptText("e.g. 300.00");

        Button saveButton = new Button("Save");

<<<<<<< Updated upstream
        form.getChildren().addAll(
                new Label("Category:"),
                categoryField,
                new Label("Category Limit:"),
                limitField,
                saveButton);

=======
        form.getChildren().addAll(new Label("Category:"), categoryField, new Label("Category Limit:"),
                limitField, saveButton);
>>>>>>> Stashed changes
        saveButton.setOnAction(event -> {

            String categoryName = categoryField.getText().trim();
            String limitText = limitField.getText().trim();

<<<<<<< Updated upstream
            // Validate the category name.
            if (categoryName.isEmpty()) {
                showError(
                        "Missing Category Name",
                        "Please enter a category name.");
                return;
            }

            Category newCategory = new Category(categoryName);

            // Prevent duplicate categories using the backend lookup.
            if (budget.getSpendingLimit(newCategory) != null) {
                showError(
                        "Duplicate Category",
                        "This category already exists.");
                return;
            }

            // Require a spending limit.
            if (limitText.isEmpty()) {
                showError(
                        "Missing Spending Limit",
                        "Please enter a spending limit.");
=======
            // Check Name
            if (categoryName.isEmpty()) {
                lblStatus.setText("Enter a category name.");
>>>>>>> Stashed changes
                return;
            }

            double limit;
<<<<<<< Updated upstream

            try {
                // Parse the limit before passing it to the backend.
                limit = Double.parseDouble(limitText);

            } catch (NumberFormatException ex) {
                showError(
                        "Invalid Spending Limit Format",
                        "Please enter a valid number, such as 300.00.");
                return;
            }

            try {

                // Apply the new category to all existing monthly budgets.
                for (Budget monthlyBudget : monthlyBudgets.values()) {

                    monthlyBudget.setSpendingLimit(
                            newCategory,
                            limit);
                }

            } catch (IllegalArgumentException ex) {

                showError(
                        "Invalid Spending Limit",
                        ex.getMessage());
=======
            try {
                limit = Double.parseDouble(limitField.getText().trim());
            } catch (NumberFormatException ex) {
                lblStatus.setText("Enter a valid limit.");
                return;
            }

            if (!Double.isFinite(limit) || limit < 0) {
                lblStatus.setText("Limit cannot be negative.");
>>>>>>> Stashed changes
                return;
            }

            refreshDisplay();

            lblStatus.setText("Category added successfully.");

            categoryStage.close();
        });

        categoryStage.setTitle("Add Category");
        categoryStage.setScene(new Scene(form, 300, 300));
        categoryStage.show();
    }

    /**
     * Displays an error dialog when an action or input is invalid.
     *
     * @param title   the error header
     * @param message the explanation shown to the user
     */
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Input Error");
        alert.setHeaderText(title);
        alert.setContentText(message);

        alert.getDialogPane().setPrefWidth(500);
        alert.getDialogPane().setMinHeight(
                javafx.scene.layout.Region.USE_PREF_SIZE);

        alert.setResizable(true);

        alert.showAndWait();
    }

    /**
     * Displays a warning without rejecting the saved transaction.
     *
     * @param title   the warning header
     * @param message the explanation shown to the user
     */
    private void showWarning(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Budget Warning");
        alert.setHeaderText(title);
        alert.setContentText(message);

        alert.getDialogPane().setPrefWidth(500);
        alert.getDialogPane().setMinHeight(
                javafx.scene.layout.Region.USE_PREF_SIZE);

        alert.setResizable(true);

        alert.showAndWait();
    }

    /**
     * Warns the user when monthly expenses exceed monthly income.
     */
    private void checkNegativeBalance() {
        if (budget.isNegativeBalance()) {
            showWarning(
                    "Negative Balance",
                    String.format(
                            "Your expenses exceed your income by $%.2f.",
                            Math.abs(budget.getMonBalance())));
        }
    }

    /**
     * Warns the user if expenses for the specified category exceed its limit.
     *
     * @param category the category to check
     */
    private void checkSpendingLimit(Category category) {

        BudgetLim lim = budget.getSpendingLimit(category);

        if (lim == null) {
            return;
        }

        if (budget.isOverLimit(category)) {

            double spent = budget.getCatTotal(category);

            double overBudget = -budget.getRemainingLimit(category);

            showWarning(
                    "Spending Limit Exceeded",
                    String.format(
                            "Category: %s%n"
                                    + "Spending Limit: $%.2f%n"
                                    + "Total Spent: $%.2f%n"
                                    + "Over Budget: $%.2f",
                            category.getName(),
                            lim.getLimit(),
                            spent,
                            overBudget));
        }
    }

    /**
     * Checks that a budget is loaded and matches the selected month.
     *
     * @return true if the selected month is active; false otherwise
     */
    private boolean validateActiveBudget() {

        if (budget == null) {
            showError(
                    "Budget Not Started",
                    "Please select a month and click Start first.");
            return false;
        }

        // Prevent actions on the previous month when Start has not been clicked.
        int selectedMonth = monthBox.getSelectionModel().getSelectedIndex() + 1;

        if (selectedMonth < 1 ||
                !YearMonth.of(year, selectedMonth).equals(activeMonth)) {

            showError(
                    "Month Not Started",
                    "Please click Start to load the selected month.");

            return false;
        }

        return true;
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
