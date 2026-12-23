
public class Product {

    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    
    public Product(int id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    
    public void increaseStock(int amount) {

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        stockQuantity += amount;

        System.out.println("Stock increased successfully!");
    }

    
    public void decreaseStock(int amount) {

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        if (amount > stockQuantity) {
            System.out.println("Error: Insufficient stock!");
            return;
        }

        stockQuantity -= amount;

        System.out.println("Stock decreased successfully!");
    }


public int getId() {
    return id;
}

public String getName() {
    return name;
}

public double getPrice() {
    return price;
}

public int getStockQuantity() {
    return stockQuantity;
}

}
