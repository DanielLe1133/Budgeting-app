package BudgetJavaFx;

public class Trans {
    private int day;
    private double amount;
    private String description;
    private Category category;
    private boolean isIncome;

    // Constructor without description
    public Trans(int day, double amount,
                 Category category, boolean isIncome) {
        this(day, amount, "", category, isIncome);
    }

    // Constructor with description
    public Trans(int day, double amount,
                 String description,
                 Category category, boolean isIncome) {

        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("Invalid day.");
        }

        this.day = day;
        setAmount(amount);
        setDescription(description);
        setCategory(category);
        this.isIncome = isIncome;
    }

    // Getters
    public int getDay() {
        return day;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isIncome() {
        return isIncome;
    }

    // Setters
    public void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero."
            );
        }

        this.amount = amount;
    }

    public void setDescription(String description) {
        if (description == null) {
            this.description = "";
        } else {
            this.description = description.trim();
        }
    }

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException(
                "Category is required."
            );
        }

        this.category = category;
    }

    public void setIncome(boolean isIncome) {
        this.isIncome = isIncome;
    }

    // Income and expense calculations
    public double getIncome() {
        if (isIncome) {
            return amount;
        }

        return 0;
    }

    public double getExpense() {
        if (!isIncome) {
            return amount;
        }

        return 0;
    }
}