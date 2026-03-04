package services;

import models.*;
import repository.ProductRepository;
import enums.ProductCategory;
import java.util.*;
import java.util.stream.Collectors;

public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(Product product) {
        productRepository.addProduct(product);
    }

    public void updateStock(String productId, int quantity) throws Exception {
        Product product = productRepository.getProduct(productId);
        if (product == null) {
            throw new Exception("Product not found");
        }
        product.addStock(quantity);
    }

    public List<Product> searchProducts(String query) {
        return productRepository.searchByName(query);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.getLowStockProducts();
    }

    public Map<ProductCategory, Double> getCategoryRevenue(List<Invoice> invoices) {
        Map<ProductCategory, Double> revenue = new HashMap<>();
        for (Invoice invoice : invoices) {
            for (InvoiceItem item : invoice.getItems()) {
                ProductCategory category = item.getProduct().getCategory();
                revenue.merge(category, item.getTotal(), Double::sum);
            }
        }
        return revenue;
    }
}
