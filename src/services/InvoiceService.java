package services;

import models.*;
import repository.*;
import enums.PaymentMethod;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class InvoiceService {
    private InvoiceRepository invoiceRepository;
    private ProductRepository productRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, ProductRepository productRepository) {
        this.invoiceRepository = invoiceRepository;
        this.productRepository = productRepository;
    }

    public Invoice createInvoice(Customer customer) {
        String invoiceId = generateInvoiceId();
        Invoice invoice = new Invoice(invoiceId, customer);
        return invoice;
    }

    public void addItemToInvoice(Invoice invoice, String productId, int quantity) throws Exception {
        Product product = productRepository.getProduct(productId);
        if (product == null) {
            throw new Exception("Product not found");
        }
        if (product.getStockQuantity() < quantity) {
            throw new Exception("Insufficient stock");
        }
        
        double discount = invoice.getCustomer().getDiscount();
        if (quantity >= 10) {
            discount += 5.0;
        }
        
        InvoiceItem item = new InvoiceItem(product, quantity, discount);
        invoice.addItem(item);
        product.reduceStock(quantity);
    }

    public void processPayment(String invoiceId, double amount, PaymentMethod method) throws Exception {
        Invoice invoice = invoiceRepository.getInvoice(invoiceId);
        if (invoice == null) {
            throw new Exception("Invoice not found");
        }
        invoice.processPayment(amount, method);
    }

    public void saveInvoice(Invoice invoice) {
        invoiceRepository.addInvoice(invoice);
    }

    private String generateInvoiceId() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return "INV" + LocalDateTime.now().format(formatter);
    }
}
