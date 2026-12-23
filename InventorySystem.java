import java.util.Scanner;

public class InventorySystem {

    // Arrays to store product names, prices, and quantities
    static String[] productNames = new String[100];
    static double[] productPrices = new double[100];
    static int[] productQuantities = new int[100];

    // Variable to track the number of products currently in the system
    static int productCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;

        // While loop to keep the program running until the user exits
        while (keepRunning) {
            System.out.println("\n--- INVENTORY MANAGEMENT SYSTEM ---");
            System.out.println("1. Add a New Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Display Inventory & Stock Alerts");
            System.out.println("4. Apply Discount");
            System.out.println("5. Exit");
            System.out.print("Please choose an option (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline

            // Switch statement for main menu navigation
            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    updateQuantity(scanner);
                    break;
                case 3:
                    displayInventory();
                    break;
                case 4:
                    applyDiscount(scanner);
                    break;
                case 5:
                    keepRunning = false;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    // Method to add a new product to the inventory
    public static void addProduct(Scanner scanner) {
        if (productCount >= 100) {
            System.out.println("Inventory is full. Cannot add more products.");
            return;
        }

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter initial quantity: ");
        int quantity = scanner.nextInt();

        productNames[productCount] = name;
        productPrices[productCount] = price;
        productQuantities[productCount] = quantity;
        productCount++;

        System.out.println("Product added successfully!");
    }

    // Method to increase or decrease a product's quantity
    public static void updateQuantity(Scanner scanner) {
        System.out.print("Enter the name of the product to update: ");
        String name = scanner.nextLine();

        int productIndex = -1;
        // For loop to find the product
        for (int i = 0; i < productCount; i++) {
            if (productNames[i].equalsIgnoreCase(name)) {
                productIndex = i;
                break;
            }
        }

        // If/else to check if the product was found
        if (productIndex != -1) {
            System.out.println("Current quantity for " + name + " is " + productQuantities[productIndex]);
            System.out.print("Enter quantity to add (use negative number for sales/decrease): ");
            int change = scanner.nextInt();

            // Prevent quantity from dropping below zero
            if (productQuantities[productIndex] + change < 0) {
                System.out.println("Error: Not enough stock to complete this sale.");
            } else {
                productQuantities[productIndex] += change;
                System.out.println("Quantity updated. New quantity: " + productQuantities[productIndex]);
            }
        } else {
            System.out.println("Product not found in inventory.");
        }
    }

    // Method to show all products and print stock alerts
    public static void displayInventory() {
        if (productCount == 0) {
            System.out.println("The inventory is currently empty.");
            return;
        }

        System.out.println("\n--- Current Inventory ---");
        // For loop to display product lists
        for (int i = 0; i < productCount; i++) {
            System.out.println("Name: " + productNames[i] + " | Price: $" + productPrices[i] + " | Quantity: " + productQuantities[i]);

            // If/else for automated notifications
            if (productQuantities[i] == 0) {
                System.out.println("   ALERT: This product is OUT OF STOCK!   ");
            } else if (productQuantities[i] < 5) {
                System.out.println("    WARNING: Low stock. Please restock soon. ");
            }
        }
        System.out.println("-------------------------");
    }

    // Method to apply a discount based on a condition
    public static void applyDiscount(Scanner scanner) {
        System.out.print("Enter the discount percentage (e.g., 10 for 10%): ");
        double discountPercent = scanner.nextDouble();

        System.out.print("Apply discount to items with quantity greater than (enter threshold): ");
        int threshold = scanner.nextInt();

        int itemsDiscounted = 0;

        for (int i = 0; i < productCount; i++) {
            // Condition: apply discount only to items above the quantity threshold
            if (productQuantities[i] > threshold) {
                double discountAmount = productPrices[i] * (discountPercent / 100);
                productPrices[i] -= discountAmount;
                itemsDiscounted++;
            }
        }

        System.out.println("Discount applied to " + itemsDiscounted + " items.");
    }
}