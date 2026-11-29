package com.springbot.repository;

import com.springbot.model.Product;
import com.springbot.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class ProductDataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public ProductDataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            List<Product> products = List.of(
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product(),
                    new Product()
            );
            products.get(0).setName("Wireless Headphones");
            products.get(0).setPrice(BigDecimal.valueOf(79.99));
            products.get(0).setDescription("Premium noise-cancelling wireless headphones with 30h battery");
            products.get(0).setCategory("electronics");
            products.get(1).setName("Running Shoes");
            products.get(1).setPrice(BigDecimal.valueOf(129.99));
            products.get(1).setDescription("Lightweight running shoes with responsive cushioning");
            products.get(1).setCategory("sports");
            products.get(2).setName("Desk Lamp");
            products.get(2).setPrice(BigDecimal.valueOf(45.50));
            products.get(2).setDescription("Adjustable LED desk lamp with USB charging port");
            products.get(2).setCategory("home");
            products.get(3).setName("Winter Jacket");
            products.get(3).setPrice(BigDecimal.valueOf(199.99));
            products.get(3).setDescription("Insulated winter jacket with water-resistant coating");
            products.get(3).setCategory("fashion");
            products.get(4).setName("Stainless Steel Water Bottle");
            products.get(4).setPrice(BigDecimal.valueOf(24.99));
            products.get(4).setDescription("500ml insulated water bottle, keeps drinks cold for 24h");
            products.get(4).setCategory("home");
            products.get(5).setName("Programming Cookbook");
            products.get(5).setPrice(BigDecimal.valueOf(34.95));
            products.get(5).setDescription("Complete guide to Java, Spring Boot, and microservices");
            products.get(5).setCategory("books");
            products.get(6).setName("Bluetooth Speaker");
            products.get(6).setPrice(BigDecimal.valueOf(59.99));
            products.get(6).setDescription("Portable Bluetooth speaker with 360 sound");
            products.get(6).setCategory("electronics");
            products.get(7).setName("Yoga Mat");
            products.get(7).setPrice(BigDecimal.valueOf(39.99));
            products.get(7).setDescription("Non-slip yoga mat, 6mm thick, eco-friendly material");
            products.get(7).setCategory("sports");
            products.get(8).setName("Coffee Maker");
            products.get(8).setPrice(BigDecimal.valueOf(89.99));
            products.get(8).setDescription("Drip coffee maker with thermal carafe, programmable timer");
            products.get(8).setCategory("home");
            products.get(9).setName("Designer Sunglasses");
            products.get(9).setPrice(BigDecimal.valueOf(149.99));
            products.get(9).setDescription("UV400 polarized sunglasses with titanium frame");
            products.get(9).setCategory("fashion");

            products.forEach(p -> productRepository.save(p));
            System.out.println("Initialized " + products.size() + " sample products");
        }
    }
}
