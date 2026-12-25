
import java.util.ArrayList;
import java.util.List;

public class Order {

    
    public enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    private int orderId;
    private List<OrderItem> items;
    private Status status;

    
    public Order(int orderId, List<OrderItem> items) {

        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.status = Status.COMPLETED;
    }

    
    public int getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public Status getStatus() {
        return status;
    }

  
    public void setStatus(Status status) {
        this.status = status;
    }
}
