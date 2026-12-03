package BudgetJavaFx;

public class BudgetLim {
    private Category category;
    private double limit;

    // Constructor
    public BudgetLim(Category category, double limit) {
        if (category == null) {
            throw new IllegalArgumentException(
                "Category is required."
            );
        }

        this.category = category;
        setLimit(limit);
    }

    // Getters
    public Category getCategory() {
        return category;
    }

    public double getLimit() {
        return limit;
    }

    // Setter
    public void setLimit(double limit) {
        if (!Double.isFinite(limit) || limit < 0) {
            throw new IllegalArgumentException(
                "Spending limit must be a non-negative finite number."
            );
        }

        this.limit = limit;
    }

    // Calculate remaining budget
    public double getRemaining(double spent) {
        return limit - spent;
    }

    // Check if spending exceeds the limit
    public boolean isOverBudget(double spent) {
        return spent > limit;
    }
}