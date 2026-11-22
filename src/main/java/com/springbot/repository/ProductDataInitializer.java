package com.springbot.repository;

import com.springbot.model.Product;
import com.springbot.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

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
                    new Product().setName("Wireless Headphones").setPrice(79.99).setDescription("Premium noise-cancelling wireless headphones with 30h battery").setCategory("electronics"),
                    new Product().setName("Running Shoes").setPrice(129.99).setDescription("Lightweight running shoes with responsive cushioning").setCategory("sports"),
                    new Product().setName("Desk Lamp").setPrice(45.50).setDescription("Adjustable LED desk lamp with USB charging port").setCategory("home"),
                    new Product().setName("Winter Jacket").setPrice(199.99).setDescription("Insulated winter jacket with water-resistant coating").setCategory("fashion"),
                    new Product().setName("Stainless Steel Water Bottle").setPrice(24.99).setDescription("500ml insulated water bottle, keeps drinks cold for 24h").setCategory("home"),
                    new Product().setName("Programming Cookbook").setPrice(34.95).setDescription("Complete guide to Java, Spring Boot, and microservices").setCategory("books"),
                    new Product().setName("Bluetooth Speaker").setPrice(59.99).setDescription("Portable Bluetooth speaker with 360° sound").setCategory("electronics"),
                    new Product().setName("Yoga Mat").setPrice(39.99).setDescription("Non-slip yoga mat, 6mm thick, eco-friendly material").setCategory("sports"),
                    new Product().setName("Coffee Maker").setPrice(89.99).setDescription("Drip coffee maker with thermal carafe, programmable timer").setCategory("home"),
                    new Product().setName("Designer Sunglasses").setPrice(149.99).setDescription("UV400 polarized sunglasses with titanium frame").setCategory("fashion")
            );

            products.forEach(p -> productRepository.save(p));
            System.out.println("Initialized " + products.size() + " sample products");
        }
    }
}
