package BudgetJavaFx;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class Dashboard extends Application {
    private Budget budget;
    private ComboBox<String> monthBox;
    ArrayList<BudgetLim> budgetLimits = new ArrayList<>();
    private TextField tfDay;
    private TextField tfCategory;
    private TextField tfIncome;
    private TextField tfExpense;
    private TextArea taContents;
    private Label lblIncome;
    private Label lblExpenses;
    private Label lblBalance;
    private Label lblStatus;
    private int year = 2026;
    private int daysInMonth;
    @Override
    public void start(Stage primaryStage) {
        monthBox = new ComboBox<>();
        monthBox.getItems().addAll(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September","October", "November", "December");
        Button btStart = new Button("Start");
        HBox dateSelection = new HBox(10, new Label("Month:"), monthBox, btStart);

        Button btCategory = new Button("Add Catergory");
        Button btIncome = new Button("Income");
        Button btExpense = new Button("Expense");
        btCategory.setOnAction(event -> category());
        btIncome.setOnAction(event -> Income());
        btExpense.setOnAction(event -> Expense());
        tfDay = new TextField();
        tfCategory = new TextField();
        tfIncome = new TextField();
        tfExpense = new TextField();

        HBox button = new HBox(10, btCategory, btIncome, btExpense);
        Button btAdd = new Button("Add Transaction");
        Button btClear = new Button("Clear Transactions");
        btClear.setOnAction(event -> clearTransactions());
        HBox buttons = new HBox(10, btClear);

        taContents = new TextArea();
        taContents.setEditable(false);
        taContents.setPrefRowCount(12);
        taContents.setStyle("-fx-font-family: 'Consolas', monospace;");
        lblIncome = new Label("Income: $0.00");
        lblExpenses = new Label("Expenses: $0.00");
        lblBalance = new Label("Balance: $0.00");

        HBox totals = new HBox(20, lblIncome, lblExpenses,lblBalance);
        lblStatus = new Label("Select a month and click Start.");

        btAdd.setDisable(true);
        btClear.setDisable(true);
        btStart.setOnAction(event -> startBudget(btAdd, btClear));
        VBox root = new VBox( 12, dateSelection,lblStatus,button, buttons,new Label("Transactions:"), taContents,totals);
        root.setPadding(new Insets(18));

        primaryStage.setTitle("Budget Dashboard");
        primaryStage.setScene(new Scene(root, 700, 650));
        primaryStage.show();
    }

    private void startBudget(Button btAdd, Button btClear) {

        if (monthBox.getValue() == null) {
    showError(
        "No Month Selected",
        "Please select a month before clicking Start."
    );
    return;
}
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;

        YearMonth selectedMonth = YearMonth.of(year, month);
        daysInMonth = selectedMonth.lengthOfMonth();

        budget = new Budget(month, year);

        refreshDisplay();

        btAdd.setDisable(false);
        btClear.setDisable(false);

        lblStatus.setText("Budget started for " + monthBox.getValue() + " (" + daysInMonth + " days)." );
    }

    private boolean addTransaction() 
    {
         if (budget == null) {
        showError(
            "Budget Not Started",
            "Please select a month and click Start first."
        );
        return false;
    }

    // Validate day format
    int day;

    try {
        day = Integer.parseInt(tfDay.getText().trim());
    } catch (NumberFormatException ex) {
        showError(
            "Invalid Date Format",
            "Please enter a whole number for the day, such as 15."
        );
        return false;
    }

    // Validate day range
    if (day < 1 || day > daysInMonth) {
        showError(
            "Invalid Date",
            "Please enter a day between 1 and "
            + daysInMonth + "."
        );
        return false;
    }

    // Validate category
    String category = tfCategory.getText().trim();

    if (category.isEmpty()) {
        showError(
            "Missing Category",
            "Please enter or select a category."
        );
        return false;
    }

    // Validate income and expense fields
    String incomeText = tfIncome.getText().trim();
    String expenseText = tfExpense.getText().trim();

    if (incomeText.isEmpty() && expenseText.isEmpty()) {
        showError(
            "Missing Amount",
            "Please enter a transaction amount."
        );
        return false;
    }

    if (!incomeText.isEmpty() && !expenseText.isEmpty()) {
        showError(
            "Invalid Transaction",
            "Please enter either income or expense, not both."
        );
        return false;
    }

    boolean isIncome = !incomeText.isEmpty();

    String amountText;

    if (isIncome) {
        amountText = incomeText;
    } else {
        amountText = expenseText;
    }

    // Validate amount format
    double amount;

    try {
        amount = Double.parseDouble(amountText);
    } catch (NumberFormatException ex) {
        showError(
            "Invalid Amount Format",
            "Please enter a valid monetary amount, such as 25.50."
        );
        return false;
    }

    // Validate amount range
    if (!Double.isFinite(amount) || amount <= 0) {
        showError(
            "Invalid Amount",
            "Amount must be a finite number greater than zero."
        );
        return false;
    }

    // Create and save transaction
    try {
        Category transactionCategory = new Category(category);

        Trans transaction = new Trans(
            day,
            amount,
            transactionCategory,
            isIncome
        );

        budget.addTrans(transaction);

    } catch (IllegalArgumentException ex) {
        showError(
            "Transaction Error",
            ex.getMessage()
        );
        return false;
    }

    refreshDisplay();

lblStatus.setText("Transaction added successfully.");

// Check warnings after adding an expense
if (!isIncome) {
    checkNegativeBalance();
    checkSpendingLimit(new Category(category));
}

tfDay.clear();
tfCategory.clear();
tfIncome.clear();
tfExpense.clear();

return true;
    }

    private void refreshDisplay() {

        if (budget == null) 
        {
            return;
        }
        StringBuilder output = new StringBuilder();
        output.append(String.format("%-5s %-16s %12s %12s%n",
            "Day", "Category", "Income", "Expense"
        ));
        output.append(
            "--------------------------------------------------------------------------\n"
        );
        List<Trans> transactions = budget.getTransactions();
        for (Trans t : transactions) 
        {
            output.append(String.format(
                "%-5d %-16s %12.2f %12.2f%n",
                t.getDay(),
                t.getCategory().getName(),
                t.getIncome(),
                t.getExpense()
            ));
        }
        output.append("\nBUDGET WARNINGS:\n");
        for (BudgetLim lim : budgetLimits) {
            double spent = 0;
            for (Trans t : transactions) {
                if (t.getCategory().getName().equalsIgnoreCase( lim.getCategory().getName())) 
                {
                	spent += t.getExpense();
                }
            }
            if (spent > lim.getLimit()) 
            {
                output.append(String.format("WARNING: %s is over budget by $%.2f%n",lim.getCategory().getName(),spent - lim.getLimit()));
            }
        }
        taContents.setText(output.toString());
        lblIncome.setText(String.format("Income: $%.2f", budget.getMonIncome()));
        lblExpenses.setText(String.format("Expenses: $%.2f",budget.getMonExpenses()));
        lblBalance.setText(String.format("Balance: $%.2f", budget.getMonBalance()));
        if (budget.isNegativeBalance()) {
    lblBalance.setStyle(
        "-fx-text-fill: red; -fx-font-weight: bold;"
    );
} else {
    lblBalance.setStyle(
        "-fx-text-fill: green; -fx-font-weight: bold;"
    );
}
    }

    private void clearTransactions() {
         if (budget == null) {
        showError(
            "Budget Not Started",
            "Please select a month and click Start first."
        );
        return;
    }

    if (budget.getTransactions().isEmpty()) {
        showError(
            "No Transactions",
            "There are no transactions to clear."
        );
        return;
    }

    boolean confirmed = showConfirmation(
        "Clear All Transactions?",
        "Are you sure you want to delete all transactions? "
        + "This action cannot be undone."
    );

    if (!confirmed) {
        lblStatus.setText("Clear transactions cancelled.");
        return;
    }

    budget.clearTransactions();

    refreshDisplay();

    lblStatus.setText("All transactions cleared.");
}
    private boolean showConfirmation(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

    alert.setTitle("Confirmation");
    alert.setHeaderText(title);
    alert.setContentText(message);

    alert.getDialogPane().setPrefWidth(500);
    alert.getDialogPane().setMinHeight(
        javafx.scene.layout.Region.USE_PREF_SIZE
    );

    alert.setResizable(true);

    return alert.showAndWait()
        .orElse(ButtonType.CANCEL) == ButtonType.OK;
}
    private void Income()
{
    if (budget == null) {
        showError(
            "Budget Not Started",
            "Please select a month and click Start first."
        );
        return;
    }

    Stage incomeStage = new Stage();
    VBox form = new VBox(10);

    TextField dayField = new TextField();
    TextField amountField = new TextField();

    ComboBox<String> categoryField = new ComboBox<>();

    for (BudgetLim lim : budgetLimits) {
        categoryField.getItems().add(
            lim.getCategory().getName()
        );
    }

    categoryField.setPromptText("Select a category");

    Button saveButton = new Button("Save");

    form.getChildren().addAll(
        new Label("Day of the Month:"), dayField,
        new Label("Category:"), categoryField,
        new Label("Amount:"), amountField,
        saveButton
    );

    saveButton.setOnAction(event -> {

        if (categoryField.getValue() == null) {
            showError(
                "Missing Category",
                "Please select a category. "
                + "If none are available, add a category first."
            );
            return;
        }

        tfDay.setText(dayField.getText());
        tfCategory.setText(categoryField.getValue());
        tfIncome.setText(amountField.getText());
        tfExpense.clear();

        if (addTransaction()) {
            incomeStage.close();
        }
    });

    incomeStage.setTitle("Add Income");
    incomeStage.setScene(new Scene(form, 300, 300));
    incomeStage.show();
}
    
    private void Expense()
    {
        if (budget == null) {
        showError(
            "Budget Not Started",
            "Please select a month and click Start first."
        );
        return;
    }
        Stage expenseStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        ComboBox<String> categoryField = new ComboBox<>();
        for (BudgetLim lim : budgetLimits) 
        {
            categoryField.getItems().add(lim.getCategory().getName());
        }
        Button saveButton = new Button("Save");

        form.getChildren().addAll(new Label("Day of the Month:"),dayField,new Label("Category:"),categoryField, 
        		new Label("Amount:"),amountField, saveButton);

        saveButton.setOnAction(event -> {

    if (categoryField.getValue() == null) {
        showError(
            "Missing Category",
            "Please select an expense category. "
            + "If none are available, add a category first."
        );
        return;
    }

    tfDay.setText(dayField.getText());
    tfCategory.setText(categoryField.getValue());
    tfExpense.setText(amountField.getText());
    tfIncome.clear();

    if (addTransaction()) {
        expenseStage.close();
    }
});
        expenseStage.setTitle("Add Expense");
        expenseStage.setScene(new Scene(form, 300, 300));
        expenseStage.show();
    }
    private void category()
    {
        if (budget == null) {
        showError(
            "Budget Not Started",
            "Please select a month and click Start first."
        );
        return;
    }
        Stage categoryStage = new Stage();
        VBox form = new VBox(10);

        TextField categoryField = new TextField();
        TextField limitField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll( new Label("Category:"),categoryField,new Label("Category Limit:"),
        		limitField,saveButton);
        saveButton.setOnAction(event -> {

    String categoryName = categoryField.getText().trim();
    String limitText = limitField.getText().trim();

    if (categoryName.isEmpty()) {
        showError(
            "Missing Category Name",
            "Please enter a category name."
        );
        return;
    }

    for (BudgetLim lim : budgetLimits) {
        if (lim.getCategory().getName()
                .equalsIgnoreCase(categoryName)) {

            showError(
                "Duplicate Category",
                "This category already exists."
            );
            return;
        }
    }

    if (limitText.isEmpty()) {
        showError(
            "Missing Spending Limit",
            "Please enter a spending limit."
        );
        return;
    }

    double limit;

    try {
        limit = Double.parseDouble(limitText);
    } catch (NumberFormatException ex) {
        showError(
            "Invalid Spending Limit Format",
            "Please enter a valid number, such as 300.00."
        );
        return;
    }

    if (!Double.isFinite(limit) || limit < 0) {
        showError(
            "Invalid Spending Limit",
            "The spending limit must be a finite "
            + "number greater than or equal to zero."
        );
        return;
    }

    try {
        Category category = new Category(categoryName);
        BudgetLim newLimit = new BudgetLim(category, limit);

        budgetLimits.add(newLimit);

    } catch (IllegalArgumentException ex) {
        showError("Category Error", ex.getMessage());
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
private void showError(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);

    alert.setTitle("Input Error");
    alert.setHeaderText(title);
    alert.setContentText(message);

    alert.getDialogPane().setPrefWidth(500);
    alert.getDialogPane().setMinHeight(
        javafx.scene.layout.Region.USE_PREF_SIZE
    );

    alert.setResizable(true);

    alert.showAndWait();
}
private void showWarning(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.WARNING);

    alert.setTitle("Budget Warning");
    alert.setHeaderText(title);
    alert.setContentText(message);

    alert.getDialogPane().setPrefWidth(500);
    alert.getDialogPane().setMinHeight(
        javafx.scene.layout.Region.USE_PREF_SIZE
    );

    alert.setResizable(true);

    alert.showAndWait();
}
private void checkNegativeBalance() {
    if (budget.isNegativeBalance()) {
        showWarning(
            "Negative Balance",
            String.format(
                "Your expenses exceed your income by $%.2f.",
                Math.abs(budget.getMonBalance())
            )
        );
    }
}
private void checkSpendingLimit(Category category) {

    for (BudgetLim lim : budgetLimits) {

        if (lim.getCategory().getName()
                .equalsIgnoreCase(category.getName())) {

            double spent = 0;

            for (Trans t : budget.getTransactions()) {

                if (t.getCategory().getName()
                        .equalsIgnoreCase(category.getName())) {

                    spent += t.getExpense();
                }
            }

            if (lim.isOverBudget(spent)) {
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
                        spent - lim.getLimit()
                    )
                );
            }

            return;
        }
    }
}
    public static void main(String[] args) {
        launch(args);
    }
}
