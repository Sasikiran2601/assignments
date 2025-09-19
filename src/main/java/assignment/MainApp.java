package assignment;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.TreeSet;

public class MainApp {
    public static void main(String[] args) {
        // Load the Spring context from the XML file
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        ProductService productService = (ProductService) context.getBean("productService");

        productService.addProduct(new Product(1, "Laptop", 1200.0));
        productService.addProduct(new Product(2, "Mouse", 25.0));
        productService.addProduct(new Product(3, "Keyboard", 75.0));
        productService.addProduct(new Product(4, "Monitor", 350.0));

        System.out.println("--- Products sorted by name ---");
        TreeSet<Product> sortedByName = productService.getProductsSortedByName();
        sortedByName.forEach(System.out::println);

        System.out.println("\n--- Products sorted by price ---");
        TreeSet<Product> sortedByPrice = productService.getProductsSortedByPrice();
        sortedByPrice.forEach(System.out::println);
    }
}
