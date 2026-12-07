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
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;

        YearMonth selectedMonth = YearMonth.of(year, month);
        daysInMonth = selectedMonth.lengthOfMonth();

        budget = new Budget(month, year);

        refreshDisplay();

        btAdd.setDisable(false);
        btClear.setDisable(false);

        lblStatus.setText("Budget started for " + monthBox.getValue() + " (" + daysInMonth + " days)." );
    }

    private void addTransaction() 
    {
        try 
        {
            if (budget == null) 
            {
                lblStatus.setText("Start a budget first.");
                return;
            }
            int day = Integer.parseInt(tfDay.getText().trim());
            if (day < 1 || day > daysInMonth) 
            {
                throw new IllegalArgumentException(
                    "Enter a valid day for the selected month."
                );
            }
            String category = tfCategory.getText().trim();
            if (category.isEmpty()) 
            {
                throw new IllegalArgumentException(
                    "Enter a category"
                );
            }
            String incomeText = tfIncome.getText().trim();
            String expenseText = tfExpense.getText().trim();
            if (incomeText.isEmpty() && expenseText.isEmpty()) 
            {
                throw new IllegalArgumentException(
                    "Enter an income or expense amount."
                );
            }
            if (!incomeText.isEmpty() && !expenseText.isEmpty()) 
            {
                throw new IllegalArgumentException(
                    "Enter income OR expense, not both."
                );
            }
            boolean isIncome = !incomeText.isEmpty();
            String amountText;
            if (isIncome == true) 
            {
                amountText = incomeText;
            } 
            else 
            {
                amountText = expenseText;
            }

            double amount = Double.parseDouble(amountText);

            if (!Double.isFinite(amount) || amount <= 0) {
                throw new IllegalArgumentException(
                    "Amount must be greater than zero."
                );
            }
            Category transactionCategory = new Category(category);
            Trans transaction = new Trans(day, amount, transactionCategory, isIncome);
            budget.addTrans(transaction);
            refreshDisplay();
            lblStatus.setText("Added successfully.");
            tfDay.clear();
            tfCategory.clear();
            tfIncome.clear();
            tfExpense.clear();
            tfDay.requestFocus();
        } 
        catch (NumberFormatException ex) 
        {
            lblStatus.setText(
                "Enter a valid day and monetary amount."
            );
        } 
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
    }

    private void clearTransactions() {
        if (budget == null) 
        {
            return;
        }
        budget.getTransactions().clear();
        refreshDisplay();
        lblStatus.setText("All transactions cleared.");
    }
    private void Income()
    {
        Stage incomeStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        TextField categoryField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll(new Label("Day of the Month:"), dayField, 
        		new Label("Category:"),categoryField,new Label("Amount:"),amountField,saveButton);

        saveButton.setOnAction(event -> {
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
    
    private void Expense()
    {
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
            if (categoryField.getValue() == null) 
            {
                lblStatus.setText("Please select a category.");
                return;}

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
    private void category()
    {
        Stage categoryStage = new Stage();
        VBox form = new VBox(10);

        TextField categoryField = new TextField();
        TextField limitField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll( new Label("Category:"),categoryField,new Label("Category Limit:"),
        		limitField,saveButton);
        saveButton.setOnAction(event -> {
            String categoryName = categoryField.getText();
            double limit = Double.parseDouble(limitField.getText());
            Category category = new Category(categoryName);
            BudgetLim budget = new BudgetLim(category, limit);
            budgetLimits.add(budget);
            categoryStage.close();
        });
        categoryStage.setTitle("Add Category");
        categoryStage.setScene(new Scene(form, 300, 300));
        categoryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
