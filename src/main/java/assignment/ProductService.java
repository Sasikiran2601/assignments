package assignment;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class ProductService {
    private final Map<Integer, Product> products = new HashMap<>();

    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    public TreeSet<Product> getProductsSortedByName() {
        // Use a lambda expression for sorting by name
        TreeSet<Product> sortedProducts = new TreeSet<>(Comparator.comparing(Product::getName));
        sortedProducts.addAll(products.values());
        return sortedProducts;
    }

    public TreeSet<Product> getProductsSortedByPrice() {
        // Use a lambda expression for sorting by price
        TreeSet<Product> sortedProducts = new TreeSet<>(Comparator.comparingDouble(Product::getPrice));
        sortedProducts.addAll(products.values());
        return sortedProducts;
    }
}