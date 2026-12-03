package BudgetJavaFx;

public class TestBudget {
    public static void main(String[] args) {

        Budget budget = new Budget(12, 2026);

        Category salary = new Category("Salary");
        Category food = new Category("Food");
        Category rent = new Category("Rent");

        Trans t1 = new Trans(1, 1500, salary, true);
        Trans t2 = new Trans(5, 100, food, false);
        Trans t3 = new Trans(5, 50, food, false);
        Trans t4 = new Trans(10, 500, rent, false);

        budget.addTrans(t1);
        budget.addTrans(t2);
        budget.addTrans(t3);
        budget.addTrans(t4);

        System.out.println("=== MONTHLY BUDGET ===");

        System.out.println("Month: " + budget.getMonth());
        System.out.println("Year: " + budget.getYear());
        System.out.println("Days: " + budget.getDaysInMonth());

        System.out.println(
            "Income: $" + budget.getMonIncome()
        );

        System.out.println(
            "Expenses: $" + budget.getMonExpenses()
        );

        System.out.println(
            "Balance: $" + budget.getMonBalance()
        );

        System.out.println(
            "Negative balance: " + budget.isNegativeBalance()
        );

        System.out.println("\n=== CATEGORY TOTALS ===");

        System.out.println(
            "Food expenses: $" + budget.getCatTotal(food)
        );

        System.out.println(
            "Rent expenses: $" + budget.getCatTotal(rent)
        );

        System.out.println(
            "Day 5 Food expenses: $" + budget.getDayTotal(5, food)
        );

        System.out.println("\n=== SPENDING LIMITS ===");

        budget.setSpendingLimit(food, 200);

        System.out.println(
            "Remaining Food budget: $" +
            budget.getRemainingLimit(food)
        );

        System.out.println(
            "Over Food budget: " + budget.isOverLimit(food)
        );

        Trans t5 = new Trans(15, 100, food, false);

        budget.addTrans(t5);

        System.out.println("\n=== AFTER NEW EXPENSE ===");

        System.out.println(
            "Food expenses: $" + budget.getCatTotal(food)
        );

        System.out.println(
            "Remaining Food budget: $" +
            budget.getRemainingLimit(food)
        );

        System.out.println(
            "Over Food budget: " + budget.isOverLimit(food)
        );

        System.out.println(
            "New balance: $" + budget.getMonBalance()
        );
    }
}

