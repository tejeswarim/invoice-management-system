package models;

import enums.PaymentMethod;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String invoiceId;
    private Customer customer;
    private LocalDateTime invoiceDate;
    private List<InvoiceItem> items;
    private PaymentMethod paymentMethod;
    private double paidAmount;
    private String status;

    public Invoice(String invoiceId, Customer customer) {
        this.invoiceId = invoiceId;
        this.customer = customer;
        this.invoiceDate = LocalDateTime.now();
        this.items = new ArrayList<>();
        this.paidAmount = 0.0;
        this.status = "PENDING";
    }

    public void addItem(InvoiceItem item) {
        items.add(item);
    }

    public double getSubtotal() {
        return items.stream().mapToDouble(InvoiceItem::getSubtotal).sum();
    }

    public double getTotalTax() {
        return items.stream().mapToDouble(InvoiceItem::getTaxAmount).sum();
    }

    public double getTotalDiscount() {
        return items.stream().mapToDouble(item -> 
            item.getSubtotal() * item.getDiscount() / 100).sum();
    }

    public double getGrandTotal() {
        return items.stream().mapToDouble(InvoiceItem::getTotal).sum();
    }

    public double getBalanceAmount() {
        return getGrandTotal() - paidAmount;
    }

    public void processPayment(double amount, PaymentMethod method) {
        this.paidAmount += amount;
        this.paymentMethod = method;
        if (paidAmount >= getGrandTotal()) {
            this.status = "PAID";
        } else {
            this.status = "PARTIAL";
        }
    }

    public String getInvoiceId() { return invoiceId; }
    public Customer getCustomer() { return customer; }
    public LocalDateTime getInvoiceDate() { return invoiceDate; }
    public List<InvoiceItem> getItems() { return items; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
    public double getPaidAmount() { return paidAmount; }

    public String toFileString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s,%s,%s,%.2f,%.2f,%s,%s",
                invoiceId, customer.getCustomerId(), invoiceDate.format(formatter),
                getGrandTotal(), paidAmount, paymentMethod != null ? paymentMethod : "NONE", status);
    }
}
