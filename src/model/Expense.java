package model;

public abstract class Expense {
    private int id;
    private String title;
    private double amount;
    private String category;
    private static int totalExpenses = 0; // Fix: was package-private

    protected Expense(int id, String title, double amount, String category) { // Fix: was package-private
        this.id = id;
        this.title = title;
        this.category = category;
        setAmount(amount);
        totalExpenses++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0.0) {
            System.out.println("ERROR: Amount must be greater than zero. Keeping previous value.");
            return; // Fix: don't silently set 0, just return
        }
        this.amount = amount;
    }

    public abstract void displayExpense(); // Fix: now public

    public void displayExpense(boolean detailed) {
        if (detailed) {
            System.out.println("ID: " + id + " | Title: " + title +
                    " | Amount: ₹" + amount + " | Category: " + category);
        } else {
            System.out.println(title + " : ₹" + amount);
        }
    }

    public boolean isExpensive() {
        return amount > 300.0;
    }

    public static void showTotalExpenses() {
        System.out.println("\nTotal Expense Entries: " + totalExpenses);
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title +
                " | Amount: ₹" + amount + " | Category: " + category;
    }
}