package repository;

import models.*;
import enums.CustomerType;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerRepository {
    private Map<String, Customer> customers = new HashMap<>();
    private static final String FILE_PATH = "data/customers.txt";

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    public List<Customer> searchByName(String name) {
        return customers.values().stream()
                .filter(c -> c.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Customer> searchByEmail(String email) {
        return customers.values().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .collect(Collectors.toList());
    }

    public void saveToFile() throws IOException {
        new File("data").mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Customer customer : customers.values()) {
                writer.println(customer.toString());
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
                Customer customer = parseCustomer(parts);
                if (customer != null) {
                    customers.put(customer.getCustomerId(), customer);
                }
            }
        }
    }

    private Customer parseCustomer(String[] parts) {
        String id = parts[0];
        CustomerType type = CustomerType.valueOf(parts[1]);
        String name = parts[2];
        String email = parts[3];
        String phone = parts[4];
        String address = parts[5];

        switch (type) {
            case REGULAR:
                return new RegularCustomer(id, name, email, phone, address);
            case PREMIUM:
                return new PremiumCustomer(id, name, email, phone, address, Double.parseDouble(parts[7]));
            case CORPORATE:
                return new CorporateCustomer(id, name, email, phone, address,
                        Double.parseDouble(parts[7]), Integer.parseInt(parts[8]), Boolean.parseBoolean(parts[9]));
            default:
                return null;
        }
    }
}
