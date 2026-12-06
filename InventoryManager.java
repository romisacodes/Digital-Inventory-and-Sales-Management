
import java.util.ArrayList;
import java.util.Comparator;

import com.inventory.inventorymanagement.Product;

public class InventoryManager {

    private ArrayList<Product> products = new ArrayList<>();

    // Add product
    public boolean addProduct(Product product) {
        if (searchById(product.getId()) != null) {
            return false; // Duplicate ID
        }

        products.add(product);
        return true;
    }

    // Remove product
    public boolean removeProduct(int id) {
        Product product = searchById(id);

        if (product != null) {
            products.remove(product);
            return true;
        }

        return false;
    }

    // Search by ID
    public Product searchById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }

    // Search by name
    public ArrayList<Product> searchByName(String name) {
        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(product);
            }
        }

        return result;
    }

    // Update product
    public boolean updateProduct(int id, String name, double price,
                                int quantity, String category, int minStockLevel) {

        Product product = searchById(id);

        if (product != null) {
            product.setName(name);
            product.setPrice(price);
            product.setQuantity(quantity);
            product.setCategory(category);
            product.setMinStockLevel(minStockLevel);

            return true;
        }

        return false;
    }

    // Get all products
    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // Sort by name
    public void sortByName() {
        products.sort(Comparator.comparing(Product::getName, String.CASE_INSENSITIVE_ORDER));
    }

    // Sort by price
    public void sortByPrice() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }

    // Sort by quantity
    public void sortByQuantity() {
        products.sort(Comparator.comparingInt(Product::getQuantity));
    }

    // Get low stock products
    public ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> lowStock = new ArrayList<>();

        for (Product product : products) {
            if (product.isLowStock()) {
                lowStock.add(product);
            }
        }

        return lowStock;
    }

    // Total inventory value
    public double getTotalInventoryValue() {
        double total = 0;

        for (Product product : products) {
            total += product.getTotalValue();
        }

        return total;
    }

    // Total number of products
    public int getTotalProducts() {
        return products.size();
    }

    // Total units in stock
    public int getTotalQuantity() {
        int total = 0;

        for (Product product : products) {
            total += product.getQuantity();
        }

        return total;
    }
}
