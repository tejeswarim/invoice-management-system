package repository;

import models.*;
import enums.PaymentMethod;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class InvoiceRepository {
    private Map<String, Invoice> invoices = new HashMap<>();
    private static final String FILE_PATH = "data/invoices.txt";
    private CustomerRepository customerRepository;

    public InvoiceRepository(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void addInvoice(Invoice invoice) {
        invoices.put(invoice.getInvoiceId(), invoice);
    }

    public Invoice getInvoice(String invoiceId) {
        return invoices.get(invoiceId);
    }

    public List<Invoice> getAllInvoices() {
        return new ArrayList<>(invoices.values());
    }

    public List<Invoice> getInvoicesByCustomer(String customerId) {
        return invoices.values().stream()
                .filter(inv -> inv.getCustomer().getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public List<Invoice> getInvoicesByDateRange(LocalDateTime start, LocalDateTime end) {
        return invoices.values().stream()
                .filter(inv -> inv.getInvoiceDate().isAfter(start) && inv.getInvoiceDate().isBefore(end))
                .collect(Collectors.toList());
    }

    public List<Invoice> getInvoicesByStatus(String status) {
        return invoices.values().stream()
                .filter(inv -> inv.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    public void saveToFile() throws IOException {
        new File("data").mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Invoice invoice : invoices.values()) {
                writer.println(invoice.toFileString());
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
                Invoice invoice = parseInvoice(parts);
                if (invoice != null) {
                    invoices.put(invoice.getInvoiceId(), invoice);
                }
            }
        }
    }

    private Invoice parseInvoice(String[] parts) {
        String invoiceId = parts[0];
        String customerId = parts[1];
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer == null) return null;

        Invoice invoice = new Invoice(invoiceId, customer);
        double paidAmount = Double.parseDouble(parts[4]);
        if (paidAmount > 0 && parts.length > 5 && !parts[5].equals("NONE")) {
            invoice.processPayment(paidAmount, PaymentMethod.valueOf(parts[5]));
        }
        return invoice;
    }
}
