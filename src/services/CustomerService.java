package services;

import models.*;
import repository.CustomerRepository;
import repository.InvoiceRepository;
import utils.ValidationUtils;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerService {
    private CustomerRepository customerRepository;
    private InvoiceRepository invoiceRepository;

    public CustomerService(CustomerRepository customerRepository, InvoiceRepository invoiceRepository) {
        this.customerRepository = customerRepository;
        this.invoiceRepository = invoiceRepository;
    }

    public void addCustomer(Customer customer) throws Exception {
        if (!ValidationUtils.isValidEmail(customer.getEmail())) {
            throw new Exception("Invalid email format");
        }
        if (!ValidationUtils.isValidPhone(customer.getPhone())) {
            throw new Exception("Invalid phone number");
        }
        customerRepository.addCustomer(customer);
    }

    public void updateCustomer(String customerId, String name, String email, String phone, String address) throws Exception {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer == null) {
            throw new Exception("Customer not found");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new Exception("Invalid email format");
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            throw new Exception("Invalid phone number");
        }
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
    }

    public List<Customer> searchCustomers(String query) {
        List<Customer> results = new ArrayList<>();
        results.addAll(customerRepository.searchByName(query));
        results.addAll(customerRepository.searchByEmail(query));
        return results.stream().distinct().collect(Collectors.toList());
    }

    public List<Invoice> getCustomerHistory(String customerId) {
        return invoiceRepository.getInvoicesByCustomer(customerId);
    }

    public double calculateCustomerLifetimeValue(String customerId) {
        return invoiceRepository.getInvoicesByCustomer(customerId).stream()
                .mapToDouble(Invoice::getGrandTotal)
                .sum();
    }

    public List<Map.Entry<Customer, Double>> getTopCustomers(int limit) {
        Map<Customer, Double> customerValues = new HashMap<>();
        for (Customer customer : customerRepository.getAllCustomers()) {
            double value = calculateCustomerLifetimeValue(customer.getCustomerId());
            customerValues.put(customer, value);
        }
        return customerValues.entrySet().stream()
                .sorted(Map.Entry.<Customer, Double>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
}
