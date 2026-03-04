package repository;

import models.*;
import enums.ProductCategory;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();
    private static final String FILE_PATH = "data/products.txt";

    public void addProduct(Product product) {
        products.put(product.getProductId(), product);
    }

    public Product getProduct(String productId) {
        return products.get(productId);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public List<Product> searchByName(String name) {
        return products.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Product> searchByCategory(ProductCategory category) {
        return products.values().stream()
                .filter(p -> p.getCategory() == category)
                .collect(Collectors.toList());
    }

    public List<Product> getLowStockProducts() {
        return products.values().stream()
                .filter(Product::isLowStock)
                .collect(Collectors.toList());
    }

    public void saveToFile() throws IOException {
        new File("data").mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Product product : products.values()) {
                writer.println(product.toString());
            }
        }
    }

    public void loadFromFile() throws IOException {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Product product = parseProduct(parts);
                if (product != null) {
                    products.put(product.getProductId(), product);
                }
            }
        }
    }

    private Product parseProduct(String[] parts) {
        String id = parts[0];
        String type = parts[1];
        String name = parts[2];
        ProductCategory category = ProductCategory.valueOf(parts[3]);
        double price = Double.parseDouble(parts[4]);
        int stock = Integer.parseInt(parts[5]);
        int reorder = Integer.parseInt(parts[6]);
        String supplier = parts[7];

        if ("PHYSICAL".equals(type)) {
            return new PhysicalProduct(id, name, category, price, stock, reorder, supplier, 0.0, "N/A");
        } else {
            return new DigitalProduct(id, name, category, price, stock, reorder, supplier, "N/A", 365);
        }
    }
}
