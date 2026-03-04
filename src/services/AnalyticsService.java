package services;

import models.*;
import repository.*;
import enums.ProductCategory;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

public class AnalyticsService {
    private InvoiceRepository invoiceRepository;
    private CustomerRepository customerRepository;

    public AnalyticsService(InvoiceRepository invoiceRepository, CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.customerRepository = customerRepository;
    }

    public Map<String, Double> getDailySales(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();
        List<Invoice> invoices = invoiceRepository.getInvoicesByDateRange(start, end);
        
        Map<String, Double> sales = new HashMap<>();
        sales.put("Total", invoices.stream().mapToDouble(Invoice::getGrandTotal).sum());
        sales.put("Count", (double) invoices.size());
        return sales;
    }

    public double getAverageOrderValue(String customerType) {
        return invoiceRepository.getAllInvoices().stream()
                .filter(inv -> inv.getCustomer().getCustomerType().name().equals(customerType))
                .mapToDouble(Invoice::getGrandTotal)
                .average()
                .orElse(0.0);
    }

    public Map<ProductCategory, Long> getSalesByCategory() {
        return invoiceRepository.getAllInvoices().stream()
                .flatMap(inv -> inv.getItems().stream())
                .collect(Collectors.groupingBy(
                    item -> item.getProduct().getCategory(),
                    Collectors.counting()
                ));
    }

    public List<Map.Entry<Product, Integer>> getTopProducts(int limit) {
        Map<Product, Integer> productSales = new HashMap<>();
        for (Invoice invoice : invoiceRepository.getAllInvoices()) {
            for (InvoiceItem item : invoice.getItems()) {
                productSales.merge(item.getProduct(), item.getQuantity(), Integer::sum);
            }
        }
        return productSales.entrySet().stream()
                .sorted(Map.Entry.<Product, Integer>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
}
