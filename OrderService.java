import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    public void placeOrder(List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("Order cannot be empty.");
            return;
        }

        Map<Integer, Integer> requestedQuantities = new HashMap<>();

        // STEP 1: Validate all items and calculate total quantities.
        for (OrderItem item : items) {

            if (item == null || item.getQuantity() <= 0 ||
                item.getPriceAtPurchase() <= 0) {

                System.out.println("Invalid order item.");
                return;
            }

            Product product = inventory.findById(item.getProductId());

            if (product == null) {
                System.out.println(
                    "Product not found: " + item.getProductId()
                );
                return;
            }

            requestedQuantities.merge(
                item.getProductId(),
                item.getQuantity(),
                Integer::sum
            );
        }

        // STEP 2: Check stock for the complete order.
        for (Map.Entry<Integer, Integer> entry :
                requestedQuantities.entrySet()) {

            Product product = inventory.findById(entry.getKey());

            if (entry.getValue() > product.getStockQuantity()) {
                System.out.println(
                    "Insufficient stock for: " + product.getName()
                );
                System.out.println("Order rejected. No stock was changed.");
                return;
            }
        }

        // STEP 3: Reduce stock only after every check passes.
        for (Map.Entry<Integer, Integer> entry :
                requestedQuantities.entrySet()) {

            Product product = inventory.findById(entry.getKey());
            product.decreaseStock(entry.getValue());
        }

        // STEP 4: Create and save the order in memory.
        Order order = new Order(nextOrderId++, items);
        orders.add(order);

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status: " + order.getStatus());
    }

    public void viewOrderHistory() {

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n========== ORDER HISTORY ==========");

        for (Order order : orders) {

            System.out.println("\nOrder ID: " + order.getOrderId());
            System.out.println("Status: " + order.getStatus());

            double grandTotal = 0;

            for (OrderItem item : order.getItems()) {

                Product product = inventory.findById(item.getProductId());

                String productName = product == null
                    ? "Product ID " + item.getProductId()
                    : product.getName();

                System.out.println("Product: " + productName);
                System.out.println("Quantity: " + item.getQuantity());
                System.out.println(
                    "Price: " + item.getPriceAtPurchase()
                );
                System.out.println("Total: " + item.getTotalPrice());

                grandTotal += item.getTotalPrice();
            }

            System.out.println("Order Total: " + grandTotal);
            System.out.println("--------------------------------");
        }
    }

    public void cancelOrder(int orderId) {

        Order selectedOrder = null;

        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                selectedOrder = order;
                break;
            }
        }

        if (selectedOrder == null) {
            System.out.println("Order not found.");
            return;
        }

        if (selectedOrder.getStatus() != Order.Status.PENDING) {
            System.out.println("Only pending orders can be cancelled.");
            return;
        }

        // Restore the stock.
        for (OrderItem item : selectedOrder.getItems()) {

            Product product = inventory.findById(item.getProductId());

            if (product != null) {
                product.increaseStock(item.getQuantity());
            }
        }

        selectedOrder.setStatus(Order.Status.CANCELLED);

        System.out.println("Order cancelled successfully.");
        System.out.println("Stock has been restored.");
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = new ArrayList<>(orders);

        nextOrderId = 1;

        for (Order order : orders) {
            if (order.getOrderId() >= nextOrderId) {
                nextOrderId = order.getOrderId() + 1;
            }
        }
    }
}