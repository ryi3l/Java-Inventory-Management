import Objects.Product;
import Objects.Inventory;

import java.util.Scanner;
public class Main {

    // Scanner
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        menu();

        scanner.close();


    }

    static void menu() {
        // Variables
        int choice;
        boolean isRunning = true;
        Inventory inventory = new Inventory();

        // Main loop for menu
        while (isRunning) { // if isRunning = true: run, else break

            // Display menu
            System.out.println("===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Remove Product");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    inventory.addProduct();
                }
                case 2 -> {
                    inventory.viewProducts();
                }
                case 3 -> {
                    inventory.searchProducts();
                }
                case 4 -> {
                    inventory.updateStock();
                }
                case 5 -> {
                    System.out.println(5);
                }
                case 6 -> {
                    System.out.println(6);
                    isRunning = false;
                }
                default -> {
                    System.out.println("ENTER A VALID CHOICE");
                }
            }
            continue;
        }
    }



}
