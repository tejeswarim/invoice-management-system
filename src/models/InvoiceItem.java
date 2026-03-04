package models;

public class InvoiceItem {
    private Product product;
    private int quantity;
    private double unitPrice;
    private double discount;
    private double taxAmount;

    public InvoiceItem(Product product, int quantity, double discount) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = product.getBasePrice();
        this.discount = discount;
        this.taxAmount = calculateTax();
    }

    private double calculateTax() {
        double subtotal = unitPrice * quantity;
        double afterDiscount = subtotal - (subtotal * discount / 100);
        return afterDiscount * product.getCategory().getTaxRate() / 100;
    }

    public double getSubtotal() {
        return unitPrice * quantity;
    }

    public double getTotal() {
        double subtotal = getSubtotal();
        double afterDiscount = subtotal - (subtotal * discount / 100);
        return afterDiscount + taxAmount;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getDiscount() { return discount; }
    public double getTaxAmount() { return taxAmount; }

    @Override
    public String toString() {
        return String.format("%s,%s,%.2f,%d,%.2f,%.2f,%.2f",
                product.getProductId(), product.getName(), unitPrice, quantity, discount, taxAmount, getTotal());
    }
}
