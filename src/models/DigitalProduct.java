package models;

import enums.ProductCategory;

public class DigitalProduct extends Product {
    private String downloadLink;
    private int licenseValidity;

    public DigitalProduct(String productId, String name, ProductCategory category,
                         double basePrice, int stockQuantity, int reorderLevel,
                         String supplier, String downloadLink, int licenseValidity) {
        super(productId, name, category, basePrice, stockQuantity, reorderLevel, supplier);
        this.downloadLink = downloadLink;
        this.licenseValidity = licenseValidity;
    }

    @Override
    public String getProductType() {
        return "DIGITAL";
    }

    public String getDownloadLink() { return downloadLink; }
    public int getLicenseValidity() { return licenseValidity; }
}
