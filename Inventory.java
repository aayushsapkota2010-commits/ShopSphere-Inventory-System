import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Invalid product.");
            return;
        }

        if (product.getId() <= 0 ||
            product.getName() == null ||
            product.getName().trim().isEmpty() ||
            product.getPrice() <= 0 ||
            product.getStockQuantity() < 0) {

            System.out.println("Invalid product details.");
            return;
        }

        if (findById(product.getId()) != null) {
            System.out.println("Product ID already exists.");
            return;
        }

        products.add(product);
        System.out.println("Product added successfully!");
    }

    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n========== PRODUCT LIST ==========");

        for (Product product : products) {
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Stock: " + product.getStockQuantity());
            System.out.println("--------------------------------");
        }
    }

    public void showLowStockProducts() {
        boolean found = false;

        System.out.println("\n========== LOW STOCK PRODUCTS ==========");

        for (Product product : products) {
            if (product.getStockQuantity() <= 5) {
                System.out.println(
                    product.getName() + " - Stock: " +
                    product.getStockQuantity()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products.");
        }
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = new ArrayList<>(products);
    }
}