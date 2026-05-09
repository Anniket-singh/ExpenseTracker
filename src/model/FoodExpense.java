package model;

public class FoodExpense extends Expense implements PaymentMethod {

    public FoodExpense(int id, String title, double amount, String category) {
        super(id, title, amount, category);
    }

    public void foodType() { // Fix: now public
        System.out.println("This is a food expense 🍔");
    }

    @Override
    public void displayExpense() { // Fix: now public
        System.out.println("🍔 FOOD EXPENSE --> " + getTitle() + " : ₹" + getAmount());
    }

    @Override
    public void pay(double amount) {
        System.out.println("💳 Paid for Food [" + getTitle() + "] : ₹" + amount);
    }
}