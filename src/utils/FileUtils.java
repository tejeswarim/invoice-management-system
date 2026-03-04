package utils;

import models.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FileUtils {
    
    public static void exportInvoiceToTXT(Invoice invoice, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("=== INVOICE ===");
            writer.println("Invoice ID: " + invoice.getInvoiceId());
            writer.println("Customer: " + invoice.getCustomer().getName());
            writer.println("Date: " + invoice.getInvoiceDate());
            writer.println("\n--- Items ---");
            for (InvoiceItem item : invoice.getItems()) {
                writer.printf("%s x%d - $%.2f%n", 
                    item.getProduct().getName(), item.getQuantity(), item.getTotal());
            }
            writer.printf("\nSubtotal: $%.2f%n", invoice.getSubtotal());
            writer.printf("Tax: $%.2f%n", invoice.getTotalTax());
            writer.printf("Discount: $%.2f%n", invoice.getTotalDiscount());
            writer.printf("Grand Total: $%.2f%n", invoice.getGrandTotal());
        }
    }

    public static void exportInvoiceToCSV(Invoice invoice, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Product,Quantity,Unit Price,Discount,Tax,Total");
            for (InvoiceItem item : invoice.getItems()) {
                writer.println(item.toString());
            }
        }
    }

    public static void createBackup(String sourceDir, String backupDir) throws IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String timestamp = LocalDateTime.now().format(formatter);
        String backupPath = backupDir + "/backup_" + timestamp;
        new File(backupPath).mkdirs();
        
        File source = new File(sourceDir);
        if (source.exists() && source.isDirectory()) {
            for (File file : source.listFiles()) {
                copyFile(file, new File(backupPath, file.getName()));
            }
        }
    }

    private static void copyFile(File source, File dest) throws IOException {
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(dest)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }
}
