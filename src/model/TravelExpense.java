package model;

public class TravelExpense extends Expense implements PaymentMethod {

    public TravelExpense(int id, String title, double amount, String category) {
        super(id, title, amount, category);
    }

    public void travelMode() { // Fix: now public
        System.out.println("This is a travel expense 🚗");
    }

    @Override
    public void displayExpense() { // Fix: now public
        System.out.println("🚗 TRAVEL EXPENSE --> " + getTitle() + " : ₹" + getAmount());
    }

    @Override
    public void pay(double amount) {
        System.out.println("💳 Paid for Travel [" + getTitle() + "] : ₹" + amount);
    }
}