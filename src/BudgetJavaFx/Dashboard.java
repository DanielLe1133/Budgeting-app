package BudgetJavaFx;

import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;


/* Interface for managing the monthly budgets*/

public class Dashboard extends Application {
	
	// Create budget
    private Budget budget;
    
    // Make List of Limits
    ArrayList<BudgetLim> budgetLimits = new ArrayList<>();
    
    // Main Dashboard Controls
    private ComboBox<String> monthBox;
    private TextField tfDay;
    private TextField tfCategory;
    private TextField tfIncome;
    private TextField tfExpense;
    private TextArea taContents;
    private TextArea taLimits;
    private Label lblIncome;
    private Label lblExpenses;
    private Label lblBalance;
    private Label lblStatus;
    
    // Calendar declarations
    private int year = 2026;
    private int daysInMonth;
    
    /*Start for Primary user interface*/
    @Override
    public void start(Stage primaryStage) {
    	
    	// Month Sections
        monthBox = new ComboBox<>();
        monthBox.getItems().addAll(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September","October", "November", "December");
        Button btStart = new Button("Start");
        HBox dateSelection = new HBox(10, new Label("Month:"), monthBox, btStart);

        // Transaction and Category Controls
        Button btCategory = new Button("Add Catergory");
        Button btIncome = new Button("Income");
        Button btExpense = new Button("Expense");
        btCategory.setOnAction(event -> category());
        btIncome.setOnAction(event -> Income());
        btExpense.setOnAction(event -> Expense());
        HBox button = new HBox(10, btCategory, btIncome, btExpense);
        
        // Clear Budget
        Button btClear = new Button("Clear Transactions");
        btClear.setOnAction(event -> clearTransactions());
        HBox buttons = new HBox(10, btClear);
        
        // Make TextFeilds
        tfDay = new TextField();
        tfCategory = new TextField();
        tfIncome = new TextField();
        tfExpense = new TextField();
        
        // Create REad Only Text Areas for Transations
        taContents = new TextArea();
        taContents.setEditable(false);
        taContents.setPrefRowCount(12);
        taContents.setStyle("-fx-font-family: 'Consolas', monospace;");
        lblIncome = new Label("Income: $0.00");
        lblExpenses = new Label("Expenses: $0.00");
        lblBalance = new Label("Balance: $0.00");

        // Create Read only Text area for Limits
        taLimits = new TextArea();
        taLimits.setEditable(false);
        taLimits.setPrefRowCount(5);
        taLimits.setStyle("-fx-font-family: 'Consolas', monospace;");
        
        // Display totals
        HBox totals = new HBox(20, lblIncome, lblExpenses,lblBalance);
        lblStatus = new Label("Select a month and click Start.");

        // Disable buttons until budget started
        btClear.setDisable(true);
        btCategory.setDisable(true);
        btIncome.setDisable(true);
        btExpense.setDisable(true);
        btStart.setOnAction(event -> startBudget(btClear, btCategory, btIncome, btExpense, btStart));
        
        // Assemble Layout
        VBox root = new VBox( 12, dateSelection,lblStatus,button, buttons,
        		new Label("Transactions:"), taContents,totals,
        		new Label("Budget Limits:"), taLimits);
        root.setPadding(new Insets(18));

        primaryStage.setTitle("Budget Dashboard");
        primaryStage.setScene(new Scene(root, 700, 650));
        primaryStage.show();
    }

    // Action after picking month
    private void startBudget(Button btClear, Button btCategory, 
    		Button btIncome,Button btExpense, Button btStart) 
    {
    	// Check if Month is selected
        if (monthBox.getValue() == null) {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid Input");
            alert.setContentText("No Month Selected");
            alert.showAndWait();
            return;
        }
    	
        // Get Month Length from Selection and refresh display
        int month = monthBox.getSelectionModel().getSelectedIndex() + 1;
        YearMonth selectedMonth = YearMonth.of(year, month);
        daysInMonth = selectedMonth.lengthOfMonth();
        budget = new Budget(month, year);
        refreshDisplay();

        // Enable and Disable Buttons and feilds as needed
        btClear.setDisable(false);
        btCategory.setDisable(false);
        btIncome.setDisable(false);
        btExpense.setDisable(false);
        btStart.setDisable(true);
        monthBox.setDisable(true);

        // Update Status
        lblStatus.setText("Budget started for " + monthBox.getValue() + " (" + daysInMonth + " days)." );
    }

    // Add Transation to Display
    private void addTransaction() 
    {
    	// Get Feilds
        int day = Integer.parseInt(tfDay.getText().trim());
        String category = tfCategory.getText().trim();
        boolean isIncome = !tfIncome.getText().isEmpty();
        String amountText;

        // Get correct Feilds
        if (isIncome) 
        {
            amountText = tfIncome.getText();
        } 
        else 
        {
            amountText = tfExpense.getText();
        }
        double amount = Double.parseDouble(amountText);

        // Add into budget
        Category transactionCategory = new Category(category);
        Trans transaction = new Trans(day, amount, transactionCategory, isIncome);
        budget.addTrans(transaction);

        // Refresh display
        refreshDisplay();
        refreshLimits(taLimits);

        // Update Label
        lblStatus.setText("Added successfully.");

        // Clear Text Feilds
        tfDay.clear();
        tfCategory.clear();
        tfIncome.clear();
        tfExpense.clear();
        tfDay.requestFocus();
    }

    // Add transations to Text Area
    private void refreshDisplay() {

    	// Check if Budget is null
        if (budget == null) 
        {
            return;
        }
        // Get Header
        StringBuilder output = new StringBuilder();
        output.append(String.format("%-5s %-16s %12s %12s%n",
            "Day", "Category", "Income", "Expense"
        ));
        output.append(
            "--------------------------------------------------------------------------\n"
        );
        
        // Add Transations to list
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
        
        // Update Labels
        taContents.setText(output.toString());
        lblIncome.setText(String.format("Income: $%.2f", budget.getMonIncome()));
        lblExpenses.setText(String.format("Expenses: $%.2f",budget.getMonExpenses()));
        lblBalance.setText(String.format("Balance: $%.2f", budget.getMonBalance()));
    }
    
    // Refresh Limits Display 
    private void refreshLimits(TextArea taLimits) {

        StringBuilder output = new StringBuilder();
        // Output spent of limits
        for (BudgetLim lim : budgetLimits) {
            double spent = 0;
            for (Trans t : budget.getTransactions()) 
            {
                if (t.getCategory().getName().equalsIgnoreCase(lim.getCategory().getName()))
                {
                    spent += t.getExpense();
                }
            }
            output.append(String.format("%-20s $%.2f spent out of $%.2f limit%n",
                    lim.getCategory().getName(),spent, lim.getLimit()));
        }
        // Get Warnings if over Budget
        List<Trans> transactions = budget.getTransactions();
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

        taLimits.setText(output.toString());
    }

    // Clear Transations and limits
    private void clearTransactions() {
        if (budget == null) 
        {
            return;
        }
        budget.getTransactions().clear();
        budgetLimits.clear();
        refreshDisplay();
        refreshLimits(taLimits);
        lblStatus.setText("All transactions and Categories cleared.");
    }
    
    // Add Income Window
    private void Income()
    {
        Stage incomeStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        TextField categoryField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll(new Label("Day of the Month:"), dayField, 
        		new Label("Category:"),categoryField,new Label("Amount:"),
        		amountField,lblStatus,saveButton);

        saveButton.setOnAction(event -> {
            int day;
            // Check Day for Valid
            try 
            {
                day = Integer.parseInt(dayField.getText().trim());
            } 
            catch (NumberFormatException ex) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a valid day.");
                alert.showAndWait();
                return;
            }
            if (day < 1 || day > daysInMonth) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Day must be between 1 and " + daysInMonth);
                alert.showAndWait();
                return;
            }

            // Check category
            if (categoryField.getText().trim().isEmpty()) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a category.");
                alert.showAndWait();
                return;
            }

            // Check amount
            double amount;
            try 
            {
                amount = Double.parseDouble(amountField.getText().trim());
            } 
            catch (NumberFormatException ex) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a valid amount.");
                alert.showAndWait();
                return;
            }

            if (!Double.isFinite(amount) || amount <= 0) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Amount must be greater than zero.");
                alert.showAndWait();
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
    private void Expense()
    {
        Stage expenseStage = new Stage();
        VBox form = new VBox(10);

        TextField dayField = new TextField();
        TextField amountField = new TextField();
        ComboBox<String> categoryField = new ComboBox<>();
        
        // Create Drop down for Categories
        for (BudgetLim lim : budgetLimits) 
        {
            categoryField.getItems().add(lim.getCategory().getName());
        }
        Button saveButton = new Button("Save");

        form.getChildren().addAll(new Label("Day of the Month:"),dayField,new Label("Category:"),categoryField, 
        		new Label("Amount:"),amountField, lblStatus, saveButton);

        saveButton.setOnAction(event -> {
            // Check day
            int day;
            try 
            {
                day = Integer.parseInt(dayField.getText().trim());
            } 
            catch (NumberFormatException ex) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a valid day.");
                alert.showAndWait();
                return;
            }
            if (day < 1 || day > daysInMonth) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Day must be between 1 and " + daysInMonth);
                alert.showAndWait();
                return;
            }

            // Check category
            if (categoryField.getValue() == null) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Please select a category.");
                alert.showAndWait();
                return;
            }

            // Check amount
            double amount;
            try 
            {
                amount = Double.parseDouble(amountField.getText().trim());
            } 
            catch (NumberFormatException ex) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a valid amount.");
                alert.showAndWait();
                return;
            }
            if (!Double.isFinite(amount) || amount <= 0) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Amount must be greater than zero.");
                alert.showAndWait();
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
    private void category()
    {
        Stage categoryStage = new Stage();
        VBox form = new VBox(10);

        TextField categoryField = new TextField();
        TextField limitField = new TextField();
        Button saveButton = new Button("Save");

        form.getChildren().addAll( new Label("Category:"),categoryField,new Label("Category Limit:"),
        		limitField,lblStatus,saveButton);
        saveButton.setOnAction(event -> {
            String categoryName = categoryField.getText().trim();

            // Check Name
            if (categoryName.isEmpty()) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a category name.");
                alert.showAndWait();
                return;
            }

            // Check Amount
            double limit;
            try 
            {
                limit = Double.parseDouble(limitField.getText().trim());
            } 
            catch (NumberFormatException ex) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Enter a valid limit.");
                alert.showAndWait();
                return;
            }

            if (!Double.isFinite(limit) || limit < 0) 
            {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Limit cannot be negative.");
                alert.showAndWait();
                return;
            }
            Category category = new Category(categoryName);
            BudgetLim budget = new BudgetLim(category, limit);
            budgetLimits.add(budget);

            refreshLimits(taLimits);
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
