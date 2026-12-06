import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            switch (ask("Choose: ")) {
                case "1" -> addItem();
                case "2" -> sell();
                case "3" -> restock();
                case "4" -> search();
                case "5" -> listByCategory();
                case "6" -> listAll();
                case "7" -> lowStock();
                case "8" -> System.out.println("Categories: " + inventory.getCategories());
                case "9" -> showHistory();
                case "0" -> running = false;
                default  -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== Inventory ===");
        System.out.println("1) Add item        6) List all (A-Z)");
        System.out.println("2) Sell            7) Low stock");
        System.out.println("3) Restock         8) Categories");
        System.out.println("4) Search by name  9) History");
        System.out.println("5) By category     0) Exit");
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static double askDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(ask(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static int askInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(ask(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static void printItems(List<Item> items) {
        if (items.isEmpty()) {
            System.out.println("Nothing found.");
            return;
        }
        for (Item item : items) {
            System.out.println(item.describe());
        }
    }

    private static void addItem() {
        String sku = ask("SKU: ");
        String name = ask("Name: ");
        String category = ask("Category: ");
        double price = askDouble("Price: ");
        int quantity = askInt("Quantity: ");
        if (inventory.addItem(sku, name, category, price, quantity)) {
            System.out.println("Added.");
        } else {
            System.out.println("Failed (empty field, negative number, or SKU already exists).");
        }
    }

    private static void sell() {
        boolean ok = inventory.sell(ask("SKU: "), askInt("Amount: "));
        System.out.println(ok ? "Sold." : "Failed (unknown SKU or not enough stock).");
    }

    private static void restock() {
        boolean ok = inventory.restock(ask("SKU: "), askInt("Amount: "));
        System.out.println(ok ? "Restocked." : "Failed (unknown SKU or invalid amount).");
    }

    private static void search() {
        printItems(inventory.searchByName(ask("Name contains: ")));
    }

    private static void listByCategory() {
        printItems(inventory.byCategory(ask("Category: ")));
    }

    private static void listAll() {
        printItems(inventory.allSorted());
        System.out.printf("Total stock value: %.2f%n", inventory.totalValue());
    }

    private static void lowStock() {
        printItems(inventory.lowStock(askInt("Threshold: ")));
    }

    private static void showHistory() {
        List<String> history = inventory.getHistory();
        if (history.isEmpty()) {
            System.out.println("No history yet.");
            return;
        }
        for (String line : history) {
            System.out.println(line);
        }
    }
}