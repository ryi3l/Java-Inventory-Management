package Objects;

import java.util.Scanner;

public class Inventory {

    private static Scanner scanner = new Scanner(System.in);

    int numberOfProducts;
    Product[] products;

    public Inventory() {
        this.products = new Product[100];
    }

    public void addProduct(){
        System.out.print("Enter product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter product quantity: ");
        int quantity = scanner.nextInt();

        Product newProduct = new Product(id, name, price, quantity);
        products[numberOfProducts] = newProduct;
        numberOfProducts++;
    }

    public void viewProducts(){
        for(int i = 0; i < numberOfProducts; i++){
            System.out.println(products[i]);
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
                int id = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {
                    if (products[i].getId() == id) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with id: " + id);
                } else {
                    System.out.println("You have selected this product:");
                    System.out.println(products[indexOfId]);
                    notExist = false;
                }
            }
            else if(choice.equals("NAME")){
                System.out.print("Type the name of the product: ");
                String name = scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {
                    if (products[i].getName().equals(name)) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with name: " + name);
                } else {
                    System.out.println("You have selected this product:");
                    System.out.println(products[indexOfId]);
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
            int id = scanner.nextInt();
            for (int i = 0; i < numberOfProducts; i++) {
                if (products[i].getId() == id) {
                    indexOfId = i;
                }
            }

            if (indexOfId == -1) {
                System.out.println("ERRROR: No product found with id: " + id);
            } else {
                System.out.println("You have selected this product:");
                System.out.println(products[indexOfId]);
                notExist = false;
            }
        }

        System.out.print("Enter the updated stock: ");
        products[indexOfId].setQuantity(scanner.nextInt());
    }

    public void removeProduct(){
        int indexOfId = -1;
        boolean notExist = true;
        String choice;

        scanner.nextLine();

        while(notExist) {
            System.out.print("Search by ID or Name?: ");
            choice = scanner.nextLine().toUpperCase();

            if (choice.equals("ID")) {
                System.out.print("Type the ID of the product: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {
                    if (products[i].getId() == id) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with id: " + id);
                } else {
                    System.out.println("Removed product:");
                    System.out.println(products[indexOfId]);

                    products[indexOfId] = null;

                    for (int j = 0; j < products.length; j++) {
                        if (products[j] == null) {
                            for (int h = j; h < products.length - 1; h++) {
                                products[h] = products[h + 1];
                            }

                            products[products.length - 1] = null;
                        }
                    }

                    numberOfProducts--;
                    notExist = false;
                }
            }
            else if(choice.equals("NAME")){
                System.out.print("Type the name of the product: ");
                String name = scanner.nextLine();
                for (int i = 0; i < numberOfProducts; i++) {
                    if (products[i].getName().equals(name)) {
                        indexOfId = i;
                    }
                }

                if (indexOfId == -1) {
                    System.out.println("ERRROR: No product found with name: " + name);
                } else {
                    System.out.println("Removed product:");
                    System.out.println(products[indexOfId]);

                    products[indexOfId] = null;

                    for (int j = 0; j < products.length; j++) {
                        if (products[j] == null) {
                            for (int h = j; h < products.length - 1; h++) {
                                products[h] = products[h + 1];
                            }

                            products[products.length - 1] = null;
                        }
                    }

                    numberOfProducts--;
                    notExist = false;
                }
            }
        }
    }
}