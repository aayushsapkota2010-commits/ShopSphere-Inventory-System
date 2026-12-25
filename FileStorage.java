import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Base64;
import java.util.List;
import java.util.Map;

public class FileStorage {

    private static final String PRODUCT_FILE = "products.txt";
    private static final String ORDER_FILE = "orders.txt";

    
    public void saveProducts(List<Product> products) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product product : products) {

                String encodedName = Base64.getEncoder().encodeToString(
                    product.getName().getBytes(StandardCharsets.UTF_8)
                );

                writer.write(
                    product.getId() + "|" +
                    encodedName + "|" +
                    product.getPrice() + "|" +
                    product.getStockQuantity()
                );

                writer.newLine();
            }

            System.out.println("Products saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    
    public List<Product> loadProducts() {

        List<Product> products = new ArrayList<>();
        File file = new File(PRODUCT_FILE);

        if (!file.exists()) {
            return products;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 4) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);

                    String name = new String(
                        Base64.getDecoder().decode(data[1]),
                        StandardCharsets.UTF_8
                    );

                    double price = Double.parseDouble(data[2]);
                    int stock = Integer.parseInt(data[3]);

                    if (id <= 0 || name.trim().isEmpty() ||
                        price <= 0 || stock < 0) {
                        continue;
                    }

                    boolean duplicate = false;

                    for (Product existing : products) {
                        if (existing.getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (!duplicate) {
                        products.add(
                            new Product(id, name, price, stock)
                        );
                    }

                } catch (Exception e) {
                    System.out.println("Skipping corrupted product record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load products: " + e.getMessage());
        }

        return products;
    }

    
    public void saveOrders(List<Order> orders) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ORDER_FILE))) {

            for (Order order : orders) {

                StringBuilder line = new StringBuilder();

                line.append(order.getOrderId())
                    .append("|")
                    .append(order.getStatus());

                for (OrderItem item : order.getItems()) {

                    line.append("|")
                        .append(item.getProductId())
                        .append(":")
                        .append(item.getQuantity())
                        .append(":")
                        .append(item.getPriceAtPurchase());
                }

                writer.write(line.toString());
                writer.newLine();
            }

            System.out.println("Orders saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    
    public List<Order> loadOrders() {

        Map<Integer, Order> orderMap = new LinkedHashMap<>();
        File file = new File(ORDER_FILE);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|");

                    if (data.length < 3) {
                        continue;
                    }

                    int orderId = Integer.parseInt(data[0]);
                    Order.Status status = Order.Status.valueOf(data[1]);

                    if (orderId <= 0) {
                        continue;
                    }

                    List<OrderItem> items = new ArrayList<>();
                    boolean valid = true;

                    for (int i = 2; i < data.length; i++) {

                        String[] itemData = data[i].split(":");

                        if (itemData.length != 3) {
                            valid = false;
                            break;
                        }

                        int productId = Integer.parseInt(itemData[0]);
                        int quantity = Integer.parseInt(itemData[1]);
                        double price = Double.parseDouble(itemData[2]);

                        if (productId <= 0 || quantity <= 0 || price <= 0) {
                            valid = false;
                            break;
                        }

                        items.add(
                            new OrderItem(productId, quantity, price)
                        );
                    }

                    if (!valid || items.isEmpty() ||
                        orderMap.containsKey(orderId)) {
                        continue;
                    }

                    Order order = new Order(orderId, items);
                    order.setStatus(status);

                    orderMap.put(orderId, order);

                } catch (Exception e) {
                    System.out.println("Skipping corrupted order record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load orders: " + e.getMessage());
        }

        return new ArrayList<>(orderMap.values());
    }
}