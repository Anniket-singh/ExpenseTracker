package service;

import model.Expense;
import model.PaymentMethod;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class User {
    private String name;
    private ArrayList<Expense> expenses; // Fix: proper generics

    public User(String name) {
        this.name = name;
        this.expenses = new ArrayList<>(); // Fix: diamond operator
    }

    public String getName() {
        return name;
    }

    public void addExpense(Expense e) {
        expenses.add(e);
    }

    public void showAllExpenses() {
        for (Expense e : expenses) { // Fix: enhanced for-each
            System.out.println(e);
        }
    }

    public void showExpensiveExpenses() {
        for (Expense e : expenses) { // Fix: enhanced for-each
            if (e.isExpensive()) {
                System.out.println("⚠ High Expense: " + e.getTitle() + " ₹" + e.getAmount());
            }
        }
    }

    public void payAllExpenses() {
        for (Expense e : expenses) { // Fix: enhanced for-each
            if (e instanceof PaymentMethod) {
                ((PaymentMethod) e).pay(e.getAmount());
            }
        }
    }

    public void saveExpensesToFile() {
        try {
            // Fix: auto-create Data/ directory if it doesn't exist
            Files.createDirectories(Paths.get("Data"));

            // Fix: try-with-resources — file always closes safely
            try (FileWriter writer = new FileWriter("Data/expenses.txt")) {
                for (Expense e : expenses) {
                    writer.write(e.toString() + "\n");
                }
            }

            System.out.println("✅ Expenses saved to Data/expenses.txt");

        } catch (IOException e) {
            System.out.println("❌ Error saving file: " + e.getMessage());
        }
    }
}