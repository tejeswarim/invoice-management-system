package models;

import enums.ProductCategory;

public abstract class Product {
    private String productId;
    private String name;
    private ProductCategory category;
    private double basePrice;
    private int stockQuantity;
    private int reorderLevel;
    private String supplier;

    public Product(String productId, String name, ProductCategory category, 
                  double basePrice, int stockQuantity, int reorderLevel, String supplier) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.basePrice = basePrice;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
        this.supplier = supplier;
    }

    public abstract String getProductType();

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public ProductCategory getCategory() { return category; }
    public double getBasePrice() { return basePrice; }
    public int getStockQuantity() { return stockQuantity; }
    public int getReorderLevel() { return reorderLevel; }
    public String getSupplier() { return supplier; }

    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    public void reduceStock(int quantity) { this.stockQuantity -= quantity; }
    public void addStock(int quantity) { this.stockQuantity += quantity; }

    public boolean isLowStock() {
        return stockQuantity <= reorderLevel;
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%.2f,%d,%d,%s",
                productId, getProductType(), name, category, basePrice, stockQuantity, reorderLevel, supplier);
    }
}
