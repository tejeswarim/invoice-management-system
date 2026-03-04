package models;

import enums.ProductCategory;

public class PhysicalProduct extends Product {
    private double weight;
    private String dimensions;

    public PhysicalProduct(String productId, String name, ProductCategory category,
                          double basePrice, int stockQuantity, int reorderLevel, 
                          String supplier, double weight, String dimensions) {
        super(productId, name, category, basePrice, stockQuantity, reorderLevel, supplier);
        this.weight = weight;
        this.dimensions = dimensions;
    }

    @Override
    public String getProductType() {
        return "PHYSICAL";
    }

    public double getWeight() { return weight; }
    public String getDimensions() { return dimensions; }
}
