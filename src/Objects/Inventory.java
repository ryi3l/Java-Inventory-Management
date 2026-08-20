package Objects;

import java.util.Scanner;

public class Inventory {

    private static Scanner scanner = new Scanner(System.in);

    int numberOfProducts;
    boolean isEmpty = true;
    int[] ids;
    String[] names;
    double[] prices;
    int[] quantities;

    int id;
    String name;
    double price;
    int quantity;

    Product product = new Product(id, name, price, quantity);


    public Inventory() {
        this.ids = new int[100];
        this.names = new String[100];
        this.prices = new double[100];
        this.quantities = new int[100];
    }

    public void addProduct(){
        System.out.print("Enter product ID: ");
        id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter product name: ");
        name = scanner.nextLine();
        System.out.print("Enter product price: ");
        price = scanner.nextDouble();
        System.out.print("Enter product quantity: ");
        quantity = scanner.nextInt();

        ids[numberOfProducts] = id;
        names[numberOfProducts] = name;
        prices[numberOfProducts] = price;
        quantities[numberOfProducts] = quantity;
        numberOfProducts++;
    }

    public void viewProducts(){
        for(int i = 0; i < numberOfProducts; i++){
            System.out.println("id: " + ids[i] + " | " + "name: " + names[i] + " | " +
                    "price: $" + prices[i] + " | " + "quantity: " + quantities[i] + " | ");
        }
    }

    public void searchProducts(){
        int indexOfId = -1;
        boolean notExist = true;
        String choice;

        scanner.nextLine();

        while(notExist) {
            System.out.print("Search by ID or Name?: ");
            choice = scanner.nextLine().toUpperCase();

            if (choice.equals("ID")) {
                System.out.print("Type the ID of the product: ");
                id = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {

                    if (ids[i] == id) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with id: " + id);
                } else {
                    System.out.println("You have selected this product:");
                    System.out.println("id: " + ids[indexOfId] + " | " + "name: " + names[indexOfId] + " | " +
                            "price: $" + prices[indexOfId] + " | " + "quantity: " + quantities[indexOfId] + " | ");
                    notExist = false;
                }
            }
            else if(choice.equals("NAME")){
                System.out.print("Type the name of the product: ");
                name = scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {

                    if (names[i].equals(name)) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with name: " + name);
                } else {
                    System.out.println("You have selected this product:");
                    System.out.println("id: " + ids[indexOfId] + " | " + "name: " + names[indexOfId] + " | " +
                            "price: $" + prices[indexOfId] + " | " + "quantity: " + quantities[indexOfId] + " | ");
                    notExist = false;
                }
            }
        }

    }

    public void updateStock() {

        int indexOfId = -1;
        boolean notExist = true;

        while(notExist) {
            System.out.print("Type the ID of the product: ");
            id = scanner.nextInt();
            for (int i = 0; i < numberOfProducts; i++) {

                if (ids[i] == id) {
                    indexOfId = i;
                }
            }

            if (indexOfId == -1) {
                System.out.println("ERRROR: No product found with id: " + id);
            } else {
                System.out.println("You have selected this product:");
                System.out.println("id: " + ids[indexOfId] + " | " + "name: " + names[indexOfId] + " | " +
                        "price: $" + prices[indexOfId] + " | " + "quantity: " + quantities[indexOfId] + " | ");
                notExist = false;
            }
        }

        System.out.print("Enter the updated stock: ");
        quantities[indexOfId] = scanner.nextInt();
    }
}
