# Invoice Management System

A comprehensive invoice management system for small businesses that handles multiple types of products, customers, and payment methods.

## Features

### Customer Management
- Three customer types: Regular, Premium, Corporate (using inheritance)
- Customer data tracking: ID, name, email, phone, address, registration date
- Premium features: Discount percentage, loyalty points
- Corporate features: Credit limit, payment terms, tax exemption status
- Email and phone validation

### Product Management
- Product categories: Electronics, Clothing, Books, Food
- Two product types: Physical products and Digital services
- Inventory tracking with stock quantity and reorder levels
- Supplier information management
- Automatic low stock alerts

### Invoice Generation
- Multi-item invoices with line items
- Automatic tax calculation (GST, VAT, Service Tax)
- Multiple discount types: Customer-based, bulk discounts
- Payment methods: Cash, Card, UPI, Net Banking
- Partial payment support

### Analytics & Reporting
- Daily, monthly, yearly sales reports using Java Streams
- Top customers by purchase amount
- Best-selling products analysis
- Category-wise revenue tracking
- Customer lifetime value calculation

### File Operations
- Save/Load customer, product, and invoice data
- Export invoices in TXT and CSV formats
- Automatic backup system with timestamps

## Project Structure

```
invoice-management-system/
├── src/
│   ├── models/
│   │   ├── Customer.java (abstract)
│   │   ├── RegularCustomer.java
│   │   ├── PremiumCustomer.java
│   │   ├── CorporateCustomer.java
│   │   ├── Product.java (abstract)
│   │   ├── PhysicalProduct.java
│   │   ├── DigitalProduct.java
│   │   ├── Invoice.java
│   │   └── InvoiceItem.java
│   ├── enums/
│   │   ├── CustomerType.java
│   │   ├── ProductCategory.java
│   │   ├── PaymentMethod.java
│   │   └── TaxType.java
│   ├── services/
│   │   ├── CustomerService.java
│   │   ├── ProductService.java
│   │   ├── InvoiceService.java
│   │   └── AnalyticsService.java
│   ├── repository/
│   │   ├── CustomerRepository.java
│   │   ├── ProductRepository.java
│   │   └── InvoiceRepository.java
│   ├── utils/
│   │   ├── ValidationUtils.java
│   │   └── FileUtils.java
│   └── InvoiceManagementSystem.java (main)
├── data/
├── exports/
├── backups/
└── README.md
```

## Java Concepts Used

- **Inheritance**: Customer and Product hierarchies
- **Polymorphism**: Different customer and product types
- **Encapsulation**: Private fields with getters/setters
- **Abstraction**: Abstract base classes
- **Enums**: CustomerType, ProductCategory, PaymentMethod, TaxType
- **Collections**: HashMap, ArrayList for data management
- **Streams & Lambdas**: Analytics and reporting
- **File I/O**: Data persistence and export
- **Exception Handling**: Input validation and error management
- **Repository Pattern**: Data access layer

## How to Run

### Using Command Line

1. Navigate to the src directory:
```bash
cd invoice-management-system/src
```

2. Compile all Java files:
```bash
javac InvoiceManagementSystem.java models/*.java enums/*.java services/*.java repository/*.java utils/*.java
```

3. Run the application:
```bash
java InvoiceManagementSystem
```

### Using Sublime Text

1. Open the project folder in Sublime Text
2. Open `InvoiceManagementSystem.java`
3. Use Sublime's build system (Ctrl+B or Cmd+B)
4. Or use Terminal within Sublime

## Usage Guide

### Adding a Customer
1. Select "Customer Management" from main menu
2. Choose "Add Customer"
3. Select customer type (Regular/Premium/Corporate)
4. Enter customer details
5. System validates email and phone format

### Creating an Invoice
1. Select "Invoice Operations"
2. Choose "Create Invoice"
3. Enter customer ID
4. Add products with quantities
5. System automatically calculates discounts and taxes
6. Process payment with preferred method

### Viewing Reports
1. Select "Reports & Analytics"
2. Choose desired report type
3. View top customers, products, or category sales
4. All reports use Java Streams for efficient processing

## Sample Data

The system starts with no data. You can add sample data through the menu or create initialization scripts.

## Data Persistence

- All data is automatically saved to the `data/` directory
- Files: customers.txt, products.txt, invoices.txt
- Backups are stored in `backups/` with timestamps
- Exports are saved in `exports/` directory

## Error Handling

- Email format validation
- Phone number validation (10 digits)
- Stock availability checks
- Customer and product existence validation
- File I/O error handling

## Future Enhancements

- Database integration
- GUI interface
- Multi-currency support
- Advanced reporting with charts
- Email invoice delivery
- Barcode scanning support

## Author

Created as a comprehensive Java project demonstrating OOP principles and modern Java features.

## License

This project is for educational purposes.
