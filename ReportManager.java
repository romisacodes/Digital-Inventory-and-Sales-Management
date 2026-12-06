
import java.util.ArrayList;
import java.util.HashMap;

import com.inventory.inventorymanagement.Product;

public class ReportManager {

    private InventoryManager inventory;

    public ReportManager(InventoryManager inventory) {
        this.inventory = inventory;
    }

    // Total inventory value
    public double getInventoryValue() {
        return inventory.getTotalInventoryValue();
    }

    // Total products
    public int getProductCount() {
        return inventory.getTotalProducts();
    }

    // Total stock units
    public int getStockCount() {
        return inventory.getTotalQuantity();
    }

    // Low stock count
    public int getLowStockCount() {
        return inventory.getLowStockProducts().size();
    }

    // Category-wise product count
    public HashMap<String, Integer> getCategoryReport() {
        HashMap<String, Integer> report = new HashMap<>();

        ArrayList<Product> products = inventory.getAllProducts();

        for (Product product : products) {
            String category = product.getCategory();

            report.put(category, report.getOrDefault(category, 0) + 1);
        }

        return report;
    }

    // Low stock report
    public ArrayList<Product> getLowStockReport() {
        return inventory.getLowStockProducts();
    }
}
