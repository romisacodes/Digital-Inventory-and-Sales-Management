
import java.io.*;
import java.util.ArrayList;

import com.inventory.inventorymanagement.Product;

public class FileManager {

    private static final String FILE_NAME = "inventory.csv";

    // Save inventory
    public static void saveInventory(InventoryManager inventory) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write("ID|Name|Price|Quantity|Category|MinStock");
            writer.newLine();

            for (Product product : inventory.getAllProducts()) {

                writer.write(
                    product.getId() + "|" +
                    product.getName() + "|" +
                    product.getPrice() + "|" +
                    product.getQuantity() + "|" +
                    product.getCategory() + "|" +
                    product.getMinStockLevel()
                );

                writer.newLine();
            }

            System.out.println("Inventory saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    // Load inventory
    public static InventoryManager loadInventory() {

        InventoryManager inventory = new InventoryManager();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return inventory;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 6) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double price = Double.parseDouble(data[2]);
                    int quantity = Integer.parseInt(data[3]);
                    String category = data[4];
                    int minStock = Integer.parseInt(data[5]);

                    Product product = new Product(
                        id, name, price, quantity, category, minStock
                    );

                    inventory.addProduct(product);
                }
            }

            System.out.println("Inventory loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading inventory: " + e.getMessage());
        }

        return inventory;
    }
}
