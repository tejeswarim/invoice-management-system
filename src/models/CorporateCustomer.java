package models;

import enums.CustomerType;

public class CorporateCustomer extends Customer {
    private double creditLimit;
    private int paymentTerms;
    private boolean taxExempt;

    public CorporateCustomer(String customerId, String name, String email, String phone,
                            String address, double creditLimit, int paymentTerms, boolean taxExempt) {
        super(customerId, name, email, phone, address);
        this.creditLimit = creditLimit;
        this.paymentTerms = paymentTerms;
        this.taxExempt = taxExempt;
    }

    @Override
    public double getDiscount() {
        return 10.0;
    }

    @Override
    public CustomerType getCustomerType() {
        return CustomerType.CORPORATE;
    }

    public double getCreditLimit() { return creditLimit; }
    public int getPaymentTerms() { return paymentTerms; }
    public boolean isTaxExempt() { return taxExempt; }

    @Override
    public String toString() {
        return super.toString() + "," + creditLimit + "," + paymentTerms + "," + taxExempt;
    }
}
