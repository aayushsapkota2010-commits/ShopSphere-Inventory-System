
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inventory = new Inventory();

        int choice;

        do {

            System.out.println("\n===== SHOPSPHERE INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Exit");
            System.out.println("6. Low Stock Alert");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = sc.nextInt();

                    Product product = new Product(id, name, price, stock);

                    inventory.addProduct(product);

                    break;

                case 2:

                    inventory.listProducts();

                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    Product p1 = inventory.findById(id);

                    if (p1 != null) {

                        System.out.print("Enter quantity to increase: ");
                        int amount = sc.nextInt();

                        p1.increaseStock(amount);

                    } else {

                        System.out.println("Product not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    Product p2 = inventory.findById(id);

                    if (p2 != null) {

                        System.out.print("Enter quantity to decrease: ");
                        int amount = sc.nextInt();

                        p2.decreaseStock(amount);

                    } else {

                        System.out.println("Product not found!");
                    }

                    break;

                case 5:

                    System.out.println("Thank you for using ShopSphere!");

                    break;

                case 6:

    System.out.print("Enter stock threshold: ");
    int threshold = sc.nextInt();

    inventory.lowStockAlert(threshold);

    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
