import java.util.*;

public class Main {
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        manager.loadFromFile();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Smart Inventory & Billing System ===");

        while (true) {
            System.out.println("\n--- Dashboard Menu ---");
            System.out.println("1. Add New Product");
            System.out.println("2. View Current Stock");
            System.out.println("3. Create Customer Bill (Sell)");
            System.out.println("4. Shut Down System");
            System.out.print("Enter choice (1-4): ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID (Integer): ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter Initial Stock Quantity: ");
                    int stock = scanner.nextInt();

                    Product newProduct = new Product(id, name, price, stock);
                    manager.addProduct(newProduct);
                    break;

                case 2:
                    manager.viewInventory();
                    break;

                case 3:
                    System.out.print("Enter Product ID to purchase: ");
                    int sellId = scanner.nextInt();

                    System.out.print("Enter Quantity to buy: ");
                    int qty = scanner.nextInt();

                    manager.sellProduct(sellId, qty);
                    break;

                case 4:
                    manager.saveToFile();
                    System.out.println("Shutting down system. Thank you for using!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid selection! Please enter a number between 1 and 4.");
            }
        }
    }
}
