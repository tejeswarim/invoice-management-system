package models;

import enums.CustomerType;

public class RegularCustomer extends Customer {
    public RegularCustomer(String customerId, String name, String email, String phone, String address) {
        super(customerId, name, email, phone, address);
    }

    @Override
    public double getDiscount() {
        return 0.0;
    }

    @Override
    public CustomerType getCustomerType() {
        return CustomerType.REGULAR;
    }
}
