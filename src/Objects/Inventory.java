package Objects;

import java.util.Scanner;

public class Inventory {

    private static Scanner scanner = new Scanner(System.in);

    // 1. Cleaner Variables: Only keep what belongs to the whole Inventory
    private int numberOfProducts;
    private Product[] productList; // The single array holding Product objects

    public Inventory() {
        // Build the array to hold up to 100 products
        this.productList = new Product[100];
        this.numberOfProducts = 0;
    }

    public void addProduct() {
        // 2. Fixed Scope: Variables for gathering data only live inside this method
        System.out.print("Enter product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter product quantity: ");
        int quantity = scanner.nextInt();

        // Build the single product bundle and save it into the array
        Product newProduct = new Product(id, name, price, quantity);
        productList[numberOfProducts] = newProduct;
        numberOfProducts++;

        System.out.println("Product added successfully!");
    }

    public void viewProducts() {
        for (int i = 0; i < numberOfProducts; i++) {
            // Extract the product bundle from the current slot
            Product p = productList[i];

            // Use getters to print its private data
            System.out.println("id: " + p.getId() + " | name: " + p.getName() +
                    " | price: $" + p.getPrice() + " | quantity: " + p.getQuantity());
        }
    }

    public void searchProducts() {
        int indexOfId = -1;

        // 3. Removed Infinite Loop: It asks once. If it fails, the method ends.
        System.out.print("Search by ID or Name?: ");
        String choice = scanner.nextLine().toUpperCase();

        if (choice.equals("ID")) {
            System.out.print("Type the ID of the product: ");
            int searchId = scanner.nextInt();
            scanner.nextLine();

            for (int i = 0; i < numberOfProducts; i++) {
                if (productList[i].getId() == searchId) {
                    indexOfId = i;
                    break; // 4. Added break to stop searching once found!
                }
            }
        } else if (choice.equals("NAME")) {
            System.out.print("Type the name of the product: ");
            String searchName = scanner.nextLine();

            for (int i = 0; i < numberOfProducts; i++) {
                // .equalsIgnoreCase ignores capital letters
                if (productList[i].getName().equalsIgnoreCase(searchName)) {
                    indexOfId = i;
                    break; // 4. Added break!
                }
            }
        }

        if (indexOfId == -1) {
            System.out.println("ERROR: No matching product found.");
        } else {
            Product foundProduct = productList[indexOfId];
            System.out.println("You have selected this product:");
            System.out.println("id: " + foundProduct.getId() + " | name: " + foundProduct.getName() +
                    " | price: $" + foundProduct.getPrice() + " | quantity: " + foundProduct.getQuantity());
        }
    }

    public void updateStock() {
        int indexOfId = -1;

        System.out.print("Type the ID of the product to update: ");
        int searchId = scanner.nextInt();

        for (int i = 0; i < numberOfProducts; i++) {
            if (productList[i].getId() == searchId) {
                indexOfId = i;
                break; // 4. Added break!
            }
        }

        if (indexOfId == -1) {
            System.out.println("ERROR: No product found with id: " + searchId);
        } else {
            Product foundProduct = productList[indexOfId];
            System.out.println("Current stock for " + foundProduct.getName() + " is: " + foundProduct.getQuantity());

            System.out.print("Enter the updated stock: ");
            int newQuantity = scanner.nextInt();

            // Use the setter method from your Product class to change it safely
            foundProduct.setQuantity(newQuantity);
            System.out.println("Stock updated successfully!");
        }
    }
}