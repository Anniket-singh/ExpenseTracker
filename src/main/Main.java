package main;

import model.Expense;
import model.FoodExpense;
import model.TravelExpense;
import service.User;

import java.util.Scanner;

public class Main {
    static int idCounter = 1; // auto-increments ID for each expense
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter your name: ");
        String userName = sc.nextLine();
        User user = new User(userName);

        System.out.println("\nWelcome, " + userName + "! 👋");

        int choice = -1;
        while (choice != 6) {
            printMenu();
            System.out.print("Enter choice: ");

            // Input safety check
            if (!sc.hasNextInt()) {
                System.out.println("❌ Invalid input. Enter a number.\n");
                sc.next();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1 -> addFoodExpense(user);
                case 2 -> addTravelExpense(user);
                case 3 -> {
                    System.out.println("\n=== All Expenses ===");
                    user.showAllExpenses();
                }
                case 4 -> {
                    System.out.println("\n=== High Value Expenses (> ₹300) ===");
                    user.showExpensiveExpenses();
                }
                case 5 -> {
                    System.out.println("\n=== Saving Expenses to File ===");
                    user.saveExpensesToFile();
                }
                case 6 -> {
                    System.out.println("\n=== Paying All Expenses ===");
                    user.payAllExpenses();
                    Expense.showTotalExpenses();
                    System.out.println("\nGoodbye, " + userName + "! 👋");
                }
                default -> System.out.println("❌ Invalid choice. Try 1–6.\n");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n╔══════════════════════════╗");
        System.out.println("║     EXPENSE TRACKER      ║");
        System.out.println("╠══════════════════════════╣");
        System.out.println("║ 1. Add Food Expense  🍔  ║");
        System.out.println("║ 2. Add Travel Expense 🚗 ║");
        System.out.println("║ 3. View All Expenses     ║");
        System.out.println("║ 4. View High Expenses ⚠  ║");
        System.out.println("║ 5. Save to File 💾       ║");
        System.out.println("║ 6. Pay & Exit            ║");
        System.out.println("╚══════════════════════════╝");
    }

    private static void addFoodExpense(User user) {
        System.out.print("Enter food item name: ");
        String title = sc.nextLine();

        double amount = getValidAmount();

        user.addExpense(new FoodExpense(idCounter++, title, amount, "Food"));
        System.out.println("✅ Food expense added!");
    }

    private static void addTravelExpense(User user) {
        System.out.print("Enter travel description: ");
        String title = sc.nextLine();

        double amount = getValidAmount();

        user.addExpense(new TravelExpense(idCounter++, title, amount, "Travel"));
        System.out.println("✅ Travel expense added!");
    }

    private static double getValidAmount() {
        double amount = -1;
        while (amount <= 0) {
            System.out.print("Enter amount (₹): ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Invalid amount. Enter a number.");
                sc.next();
            } else {
                amount = sc.nextDouble();
                sc.nextLine();
                if (amount <= 0) {
                    System.out.println("❌ Amount must be greater than zero.");
                }
            }
        }
        return amount;
    }
}