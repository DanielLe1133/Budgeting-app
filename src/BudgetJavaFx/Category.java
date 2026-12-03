package BudgetJavaFx;

public class Category {
    private String name;

    public Category(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Category cannot be empty."
            );
        }

        this.name = name.trim();
    }

    @Override
    public String toString() {
        return name;
    }
}