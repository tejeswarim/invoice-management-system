package models;

import enums.CustomerType;

public class PremiumCustomer extends Customer {
    private double discountPercentage;
    private int loyaltyPoints;

    public PremiumCustomer(String customerId, String name, String email, String phone, 
                          String address, double discountPercentage) {
        super(customerId, name, email, phone, address);
        this.discountPercentage = discountPercentage;
        this.loyaltyPoints = 0;
    }

    @Override
    public double getDiscount() {
        return discountPercentage;
    }

    @Override
    public CustomerType getCustomerType() {
        return CustomerType.PREMIUM;
    }

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void addLoyaltyPoints(int points) { this.loyaltyPoints += points; }

    @Override
    public String toString() {
        return super.toString() + "," + discountPercentage + "," + loyaltyPoints;
    }
}
