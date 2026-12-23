
import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Product> products = new ArrayList<>();




public void addProduct(Product product) {

    
    if (findById(product.getId()) != null) {
        System.out.println("Error: Product ID already exists!");
        return;
    }

    
    if (product.getId() <= 0 ||
        product.getName().trim().isEmpty() ||
        product.getPrice() < 0 ||
        product.getStockQuantity() < 0) {

        System.out.println("Error: Invalid product details!");
        return;
    }

    products.add(product);

    System.out.println("Product added successfully!");
}


public void lowStockAlert(int threshold) {

    boolean found = false;

    System.out.println("\n----- LOW STOCK PRODUCTS -----");

    for (Product product : products) {

        if (product.getStockQuantity() < threshold) {

            System.out.println(
                product.getName() +
                " - Stock: " +
                product.getStockQuantity()
            );

            found = true;
        }
    }

    if (!found) {
        System.out.println("No low stock products found!");
    }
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
        System.out.println("No products available!");
        return;
    }

    System.out.println("\n----- PRODUCT LIST -----");

    for (Product product : products) {

        System.out.println("ID: " + product.getId());
        System.out.println("Name: " + product.getName());
        System.out.println("Price: " +
                String.format("%.2f", product.getPrice()));
        System.out.println("Stock: " + product.getStockQuantity());

        System.out.println("------------------------");
    }
}


}
