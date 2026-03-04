package enums;

public enum ProductCategory {
    ELECTRONICS(18.0),
    CLOTHING(12.0),
    BOOKS(5.0),
    FOOD(5.0);

    private final double taxRate;

    ProductCategory(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getTaxRate() {
        return taxRate;
    }
}
