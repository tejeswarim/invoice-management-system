import models.*;
import services.*;
import repository.*;
import enums.*;
import utils.*;
import java.util.*;
import java.time.LocalDate;

public class InvoiceManagementSystem {
    private CustomerRepository customerRepo;
    private ProductRepository productRepo;
    private InvoiceRepository invoiceRepo;
    private CustomerService customerService;
    private ProductService productService;
    private InvoiceService invoiceService;
    private AnalyticsService analyticsService;
    private Scanner scanner;

    public InvoiceManagementSystem() {
        customerRepo = new CustomerRepository();
        productRepo = new ProductRepository();
        invoiceRepo = new InvoiceRepository(customerRepo);
        customerService = new CustomerService(customerRepo, invoiceRepo);
        productService = new ProductService(productRepo);
        invoiceService = new InvoiceService(invoiceRepo, productRepo);
        analyticsService = new AnalyticsService(invoiceRepo, customerRepo);
        scanner = new Scanner(System.in);
        loadData();
    }

    private void loadData() {
        try {
            customerRepo.loadFromFile();
            productRepo.loadFromFile();
            invoiceRepo.loadFromFile();
        } catch (Exception e) {
            System.out.println("No existing data found. Starting fresh.");
        }
    }

    private void saveData() {
        try {
            customerRepo.saveToFile();
            productRepo.saveToFile();
            invoiceRepo.saveToFile();
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public void run() {
        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter choice: ");
            
            switch (choice) {
                case 1: customerManagementMenu(); break;
                case 2: productManagementMenu(); break;
                case 3: invoiceOperationsMenu(); break;
                case 4: reportsMenu(); break;
                case 5: fileOperationsMenu(); break;
                case 0: 
                    saveData();
                    System.out.println("Goodbye!");
                    return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n=== INVOICE MANAGEMENT SYSTEM ===");
        System.out.println("1. Customer Management");
        System.out.println("2. Product Management");
        System.out.println("3. Invoice Operations");
        System.out.println("4. Reports & Analytics");
        System.out.println("5. File Operations");
        System.out.println("0. Exit");
    }

    private void customerManagementMenu() {
        System.out.println("\n--- Customer Management ---");
        System.out.println("1. Add Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Search Customer");
        System.out.println("4. View Customer History");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: addCustomer(); break;
            case 2: updateCustomer(); break;
            case 3: searchCustomer(); break;
            case 4: viewCustomerHistory(); break;
        }
    }

    private void addCustomer() {
        System.out.println("\nCustomer Type: 1-Regular, 2-Premium, 3-Corporate");
        int type = getIntInput("Enter type: ");
        
        String id = "CUST" + System.currentTimeMillis();
        String name = getStringInput("Name: ");
        String email = getStringInput("Email: ");
        String phone = getStringInput("Phone: ");
        String address = getStringInput("Address: ");
        
        try {
            Customer customer;
            if (type == 2) {
                double discount = getDoubleInput("Discount %: ");
                customer = new PremiumCustomer(id, name, email, phone, address, discount);
            } else if (type == 3) {
                double credit = getDoubleInput("Credit Limit: ");
                int terms = getIntInput("Payment Terms (days): ");
                boolean taxExempt = getStringInput("Tax Exempt (y/n): ").equalsIgnoreCase("y");
                customer = new CorporateCustomer(id, name, email, phone, address, credit, terms, taxExempt);
            } else {
                customer = new RegularCustomer(id, name, email, phone, address);
            }
            customerService.addCustomer(customer);
            System.out.println("Customer added successfully! ID: " + id);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateCustomer() {
        String id = getStringInput("Customer ID: ");
        String name = getStringInput("New Name: ");
        String email = getStringInput("New Email: ");
        String phone = getStringInput("New Phone: ");
        String address = getStringInput("New Address: ");
        
        try {
            customerService.updateCustomer(id, name, email, phone, address);
            System.out.println("Customer updated successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchCustomer() {
        String query = getStringInput("Search (name/email): ");
        List<Customer> results = customerService.searchCustomers(query);
        
        if (results.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            for (Customer c : results) {
                System.out.printf("%s - %s (%s)%n", c.getCustomerId(), c.getName(), c.getEmail());
            }
        }
    }

    private void viewCustomerHistory() {
        String id = getStringInput("Customer ID: ");
        List<Invoice> history = customerService.getCustomerHistory(id);
        double lifetime = customerService.calculateCustomerLifetimeValue(id);
        
        System.out.println("\nInvoice History:");
        for (Invoice inv : history) {
            System.out.printf("%s - $%.2f (%s)%n", 
                inv.getInvoiceId(), inv.getGrandTotal(), inv.getStatus());
        }
        System.out.printf("Lifetime Value: $%.2f%n", lifetime);
    }

    private void productManagementMenu() {
        System.out.println("\n--- Product Management ---");
        System.out.println("1. Add Product");
        System.out.println("2. Update Stock");
        System.out.println("3. Search Product");
        System.out.println("4. View Low Stock Items");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: addProduct(); break;
            case 2: updateStock(); break;
            case 3: searchProduct(); break;
            case 4: viewLowStock(); break;
        }
    }

    private void addProduct() {
        System.out.println("\nProduct Type: 1-Physical, 2-Digital");
        int type = getIntInput("Enter type: ");
        
        String id = "PROD" + System.currentTimeMillis();
        String name = getStringInput("Name: ");
        System.out.println("Category: 1-Electronics, 2-Clothing, 3-Books, 4-Food");
        int catChoice = getIntInput("Enter category: ");
        ProductCategory category = ProductCategory.values()[catChoice - 1];
        double price = getDoubleInput("Price: ");
        int stock = getIntInput("Stock: ");
        int reorder = getIntInput("Reorder Level: ");
        String supplier = getStringInput("Supplier: ");
        
        Product product;
        if (type == 1) {
            double weight = getDoubleInput("Weight (kg): ");
            String dimensions = getStringInput("Dimensions: ");
            product = new PhysicalProduct(id, name, category, price, stock, reorder, supplier, weight, dimensions);
        } else {
            String link = getStringInput("Download Link: ");
            int validity = getIntInput("License Validity (days): ");
            product = new DigitalProduct(id, name, category, price, stock, reorder, supplier, link, validity);
        }
        
        productService.addProduct(product);
        System.out.println("Product added successfully! ID: " + id);
    }

    private void updateStock() {
        String id = getStringInput("Product ID: ");
        int quantity = getIntInput("Quantity to add: ");
        
        try {
            productService.updateStock(id, quantity);
            System.out.println("Stock updated successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void searchProduct() {
        String query = getStringInput("Search product name: ");
        List<Product> results = productService.searchProducts(query);
        
        if (results.isEmpty()) {
            System.out.println("No products found.");
        } else {
            for (Product p : results) {
                System.out.printf("%s - %s ($%.2f) Stock: %d%n", 
                    p.getProductId(), p.getName(), p.getBasePrice(), p.getStockQuantity());
            }
        }
    }

    private void viewLowStock() {
        List<Product> lowStock = productService.getLowStockProducts();
        
        if (lowStock.isEmpty()) {
            System.out.println("No low stock items.");
        } else {
            System.out.println("\nLow Stock Alert:");
            for (Product p : lowStock) {
                System.out.printf("%s - %s: %d (Reorder: %d)%n", 
                    p.getProductId(), p.getName(), p.getStockQuantity(), p.getReorderLevel());
            }
        }
    }

    private void invoiceOperationsMenu() {
        System.out.println("\n--- Invoice Operations ---");
        System.out.println("1. Create Invoice");
        System.out.println("2. View Invoice");
        System.out.println("3. Process Payment");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: createInvoice(); break;
            case 2: viewInvoice(); break;
            case 3: processPayment(); break;
        }
    }

    private void createInvoice() {
        String custId = getStringInput("Customer ID: ");
        Customer customer = customerRepo.getCustomer(custId);
        
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }
        
        Invoice invoice = invoiceService.createInvoice(customer);
        System.out.println("Invoice created: " + invoice.getInvoiceId());
        
        while (true) {
            String prodId = getStringInput("Product ID (or 'done'): ");
            if (prodId.equalsIgnoreCase("done")) break;
            
            int quantity = getIntInput("Quantity: ");
            
            try {
                invoiceService.addItemToInvoice(invoice, prodId, quantity);
                System.out.println("Item added!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        invoiceService.saveInvoice(invoice);
        System.out.printf("\nInvoice Total: $%.2f%n", invoice.getGrandTotal());
    }

    private void viewInvoice() {
        String id = getStringInput("Invoice ID: ");
        Invoice invoice = invoiceRepo.getInvoice(id);
        
        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }
        
        System.out.println("\n=== Invoice " + invoice.getInvoiceId() + " ===");
        System.out.println("Customer: " + invoice.getCustomer().getName());
        System.out.println("Date: " + invoice.getInvoiceDate());
        System.out.println("\nItems:");
        for (InvoiceItem item : invoice.getItems()) {
            System.out.printf("%s x%d - $%.2f%n", 
                item.getProduct().getName(), item.getQuantity(), item.getTotal());
        }
        System.out.printf("\nSubtotal: $%.2f%n", invoice.getSubtotal());
        System.out.printf("Tax: $%.2f%n", invoice.getTotalTax());
        System.out.printf("Discount: $%.2f%n", invoice.getTotalDiscount());
        System.out.printf("Grand Total: $%.2f%n", invoice.getGrandTotal());
        System.out.printf("Paid: $%.2f%n", invoice.getPaidAmount());
        System.out.printf("Balance: $%.2f%n", invoice.getBalanceAmount());
        System.out.println("Status: " + invoice.getStatus());
    }

    private void processPayment() {
        String id = getStringInput("Invoice ID: ");
        double amount = getDoubleInput("Payment Amount: ");
        System.out.println("Payment Method: 1-Cash, 2-Card, 3-UPI, 4-Net Banking");
        int methodChoice = getIntInput("Enter method: ");
        PaymentMethod method = PaymentMethod.values()[methodChoice - 1];
        
        try {
            invoiceService.processPayment(id, amount, method);
            System.out.println("Payment processed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void reportsMenu() {
        System.out.println("\n--- Reports & Analytics ---");
        System.out.println("1. Daily Sales Report");
        System.out.println("2. Top Customers");
        System.out.println("3. Top Products");
        System.out.println("4. Category Sales");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: dailySalesReport(); break;
            case 2: topCustomersReport(); break;
            case 3: topProductsReport(); break;
            case 4: categorySalesReport(); break;
        }
    }

    private void dailySalesReport() {
        Map<String, Double> sales = analyticsService.getDailySales(LocalDate.now());
        System.out.printf("\nToday's Sales: $%.2f%n", sales.get("Total"));
        System.out.printf("Orders: %.0f%n", sales.get("Count"));
    }

    private void topCustomersReport() {
        List<Map.Entry<Customer, Double>> top = customerService.getTopCustomers(5);
        System.out.println("\nTop 5 Customers:");
        for (Map.Entry<Customer, Double> entry : top) {
            System.out.printf("%s - $%.2f%n", entry.getKey().getName(), entry.getValue());
        }
    }

    private void topProductsReport() {
        List<Map.Entry<Product, Integer>> top = analyticsService.getTopProducts(5);
        System.out.println("\nTop 5 Products:");
        for (Map.Entry<Product, Integer> entry : top) {
            System.out.printf("%s - %d units%n", entry.getKey().getName(), entry.getValue());
        }
    }

    private void categorySalesReport() {
        Map<ProductCategory, Long> sales = analyticsService.getSalesByCategory();
        System.out.println("\nSales by Category:");
        for (Map.Entry<ProductCategory, Long> entry : sales.entrySet()) {
            System.out.printf("%s: %d items%n", entry.getKey(), entry.getValue());
        }
    }

    private void fileOperationsMenu() {
        System.out.println("\n--- File Operations ---");
        System.out.println("1. Export Invoice");
        System.out.println("2. Backup Data");
        System.out.println("3. Save All Data");
        
        int choice = getIntInput("Enter choice: ");
        
        switch (choice) {
            case 1: exportInvoice(); break;
            case 2: backupData(); break;
            case 3: saveData(); System.out.println("Data saved!"); break;
        }
    }

    private void exportInvoice() {
        String id = getStringInput("Invoice ID: ");
        Invoice invoice = invoiceRepo.getInvoice(id);
        
        if (invoice == null) {
            System.out.println("Invoice not found!");
            return;
        }
        
        System.out.println("Format: 1-TXT, 2-CSV");
        int format = getIntInput("Enter format: ");
        
        try {
            if (format == 1) {
                FileUtils.exportInvoiceToTXT(invoice, "exports/" + id + ".txt");
            } else {
                FileUtils.exportInvoiceToCSV(invoice, "exports/" + id + ".csv");
            }
            new java.io.File("exports").mkdirs();
            System.out.println("Invoice exported successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void backupData() {
        try {
            FileUtils.createBackup("data", "backups");
            System.out.println("Backup created successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Invalid input. " + prompt);
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static void main(String[] args) {
        InvoiceManagementSystem system = new InvoiceManagementSystem();
        system.run();
    }
}
