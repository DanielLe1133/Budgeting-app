package BudgetJavaFx;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class Budget {
    private int month;
    private int year;
    private List<Trans> trans;
    private List<BudgetLim> limits;

    public Budget(int month, int year) {
        YearMonth.of(year, month);

        this.month = month;
        this.year = year;
        this.trans = new ArrayList<>();
        this.limits = new ArrayList<>();
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public int getDaysInMonth() {
        return YearMonth.of(year, month).lengthOfMonth();
    }
    // Transaction Management

    public void addTrans(Trans transaction) {
        validateTransaction(transaction);
        trans.add(transaction);
    }

    public void removeTrans(Trans transaction) {
        trans.remove(transaction);
    }

    public void updateTrans(Trans oldTrans, Trans newTrans) {
        validateTransaction(newTrans);

        int index = trans.indexOf(oldTrans);

        if (index == -1) {
            throw new IllegalArgumentException(
                    "Transaction not found.");
        }

        trans.set(index, newTrans);
    }

    public List<Trans> getTransactions() {
        return trans;
    }

    public void clearTransactions() {
        trans.clear();
    }

    private void validateTransaction(Trans transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException(
                    "Transaction cannot be null.");
        }

        if (transaction.getDay() < 1 ||
                transaction.getDay() > getDaysInMonth()) {

            throw new IllegalArgumentException(
                    "Invalid day for the selected month.");
        }
    }
    // Monthly Calculations

    public double getMonIncome() {
        double total = 0;

        for (Trans t : trans) {
            total += t.getIncome();
        }

        return total;
    }

    public double getMonExpenses() {
        double total = 0;

        for (Trans t : trans) {
            total += t.getExpense();
        }

        return total;
    }

    public double getMonBalance() {
        return getMonIncome() - getMonExpenses();
    }

    public boolean isNegativeBalance() {
        return getMonBalance() < 0;
    }
    // Daily and Category Calculations

    public double getDayTotal(int day, Category category) {
        double total = 0;

        for (Trans t : trans) {
            if (t.getDay() == day &&
                    sameCategory(t.getCategory(), category)) {

                total += t.getExpense();
            }
        }

        return total;
    }

    public double getCatTotal(Category category) {
        double total = 0;

        for (Trans t : trans) {
            if (sameCategory(t.getCategory(), category)) {
                total += t.getExpense();
            }
        }

        return total;
    }

    public List<Trans> getTransactionsByDay(int day) {
        List<Trans> result = new ArrayList<>();

        for (Trans t : trans) {
            if (t.getDay() == day) {
                result.add(t);
            }
        }

        return result;
    }

    private boolean sameCategory(Category c1, Category c2) {
        return c1 != null &&
                c2 != null &&
                c1.getName().equalsIgnoreCase(c2.getName());
    }
    // Spending Limits

    public void setSpendingLimit(Category category, double limit) {
        BudgetLim newLimit = new BudgetLim(category, limit);

        for (BudgetLim b : limits) {
            if (sameCategory(b.getCategory(), category)) {
                b.setLimit(limit);
                return;
            }
        }

        limits.add(newLimit);
    }

    public BudgetLim getSpendingLimit(Category category) {
        for (BudgetLim b : limits) {
            if (sameCategory(b.getCategory(), category)) {
                return b;
            }
        }

        return null;
    }

    public List<BudgetLim> getLimits() {
        return new ArrayList<>(limits);
    }

    public boolean isOverLimit(Category category) {
        BudgetLim b = getSpendingLimit(category);

        if (b == null) {
            return false;
        }

        double spent = getCatTotal(category);

        return b.isOverBudget(spent);
    }

    public double getRemainingLimit(Category category) {
        BudgetLim b = getSpendingLimit(category);

        if (b == null) {
            return Double.POSITIVE_INFINITY;
        }

        double spent = getCatTotal(category);

        return b.getRemaining(spent);
    }

    public void removeSpendingLimit(Category category) {
        BudgetLim b = getSpendingLimit(category);

        if (b != null) {
            limits.remove(b);
        }
    }
}