import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        FileStorage storage = new FileStorage();

        // Load previously saved products.
        inventory.setProducts(storage.loadProducts());

        // Create order service and load previous orders.
        OrderService orderService = new OrderService(inventory);
        orderService.setOrders(storage.loadOrders());

        System.out.println("==================================");
        System.out.println("       WELCOME TO SHOPSPHERE");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Low Stock Alert");
            System.out.println("6. Place Order");
            System.out.println("7. View Order History");
            System.out.println("8. Cancel Order");
            System.out.println("9. Save and Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct(inventory);
                    break;

                case 2:
                    inventory.listProducts();
                    break;

                case 3:
                    changeStock(inventory, true);
                    break;

                case 4:
                    changeStock(inventory, false);
                    break;

                case 5:
                    inventory.showLowStockProducts();
                    break;

                case 6:
                    placeOrder(inventory, orderService);
                    break;

                case 7:
                    orderService.viewOrderHistory();
                    break;

                case 8:
                    int orderId = readInt("Enter Order ID to cancel: ");
                    orderService.cancelOrder(orderId);
                    break;

                case 9:
                    storage.saveProducts(inventory.getProducts());
                    storage.saveOrders(orderService.getOrders());

                    System.out.println("Thank you for using ShopSphere!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    // ADD PRODUCT
    private static void addProduct(Inventory inventory) {

        System.out.println("\n========== ADD PRODUCT ==========");

        int id = readInt("Enter Product ID: ");

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine().trim();

        double price = readDouble("Enter Product Price: ");

        int stock = readInt("Enter Initial Stock: ");

        Product product = new Product(id, name, price, stock);

        inventory.addProduct(product);
    }

    // INCREASE OR DECREASE STOCK
    private static void changeStock(Inventory inventory, boolean increase) {

        int id = readInt("Enter Product ID: ");

        Product product = inventory.findById(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int quantity = readInt("Enter Quantity: ");

        try {
            if (increase) {
                product.increaseStock(quantity);
                System.out.println("Stock increased successfully.");
            } else {
                product.decreaseStock(quantity);
                System.out.println("Stock decreased successfully.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // PLACE ORDER
    private static void placeOrder(
            Inventory inventory,
            OrderService orderService) {

        if (inventory.getProducts().isEmpty()) {
            System.out.println("Add products before placing an order.");
            return;
        }

        List<OrderItem> items = new ArrayList<>();

        System.out.println("\n========== PLACE ORDER ==========");

        inventory.listProducts();

        boolean addingItems = true;

        while (addingItems) {

            int productId = readInt("Enter Product ID: ");

            Product product = inventory.findById(productId);

            if (product == null) {
                System.out.println("Product not found.");
            } else {

                int quantity = readInt("Enter Quantity: ");

                if (quantity <= 0) {
                    System.out.println("Quantity must be positive.");
                } else {
                    // Save the current product price at purchase time.
                    OrderItem item = new OrderItem(
                        productId,
                        quantity,
                        product.getPrice()
                    );

                    items.add(item);
                    System.out.println("Item added to order.");
                }
            }

            System.out.print("Add another item? (yes/no): ");
            String answer = scanner.nextLine().trim();

            addingItems = answer.equalsIgnoreCase("yes")
                       || answer.equalsIgnoreCase("y");
        }

        orderService.placeOrder(items);
    }

    // READ INTEGER SAFELY
    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // READ DOUBLE SAFELY
    private static double readDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}