package com.example.lebaongoc2092J2EE;

import com.example.lebaongoc2092J2EE.entity.Category;
import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.entity.User;
import com.example.lebaongoc2092J2EE.repository.CategoryRepository;
import com.example.lebaongoc2092J2EE.repository.ProductRepository;
import com.example.lebaongoc2092J2EE.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Always refresh data - delete old users, products and categories
        productRepository.deleteAll();
        categoryRepository.deleteAll();
        userRepository.deleteAll();

        // Create default users for testing
        User user1 = new User();
        user1.setEmail("user@example.com");
        user1.setPassword("123456");
        user1.setName("Nguyễn Văn A");
        userRepository.save(user1);

        User user2 = new User();
        user2.setEmail("demo@test.com");
        user2.setPassword("123456");
        user2.setName("Trần Thị B");
        userRepository.save(user2);

        // Create categories
        Category electronics = new Category("Electronics");
        Category clothing = new Category("Clothing");
        Category books = new Category("Books");
        Category furniture = new Category("Furniture");

        categoryRepository.save(electronics);
        categoryRepository.save(clothing);
        categoryRepository.save(books);
        categoryRepository.save(furniture);

        // Create products with placeholder images
            productRepository.save(new Product("Laptop", 999.99, "https://via.placeholder.com/300x200?text=Laptop", "High-performance laptop with i7 processor", electronics));
            productRepository.save(new Product("iPhone 15", 799.99, "https://via.placeholder.com/300x200?text=iPhone", "Latest iPhone with A18 chip", electronics));
            productRepository.save(new Product("Wireless Mouse", 29.99, "https://via.placeholder.com/300x200?text=Mouse", "Ergonomic wireless mouse", electronics));
            productRepository.save(new Product("USB-C Cable", 15.99, "https://via.placeholder.com/300x200?text=Cable", "Fast charging USB-C cable", electronics));
            productRepository.save(new Product("Mechanical Keyboard", 149.99, "https://via.placeholder.com/300x200?text=Keyboard", "RGB mechanical gaming keyboard", electronics));

            productRepository.save(new Product("Cotton T-Shirt", 19.99, "https://via.placeholder.com/300x200?text=TShirt", "Comfortable cotton t-shirt", clothing));
            productRepository.save(new Product("Blue Jeans", 49.99, "https://via.placeholder.com/300x200?text=Jeans", "Classic denim jeans", clothing));
            productRepository.save(new Product("Leather Jacket", 199.99, "https://via.placeholder.com/300x200?text=Jacket", "Premium leather jacket", clothing));
            productRepository.save(new Product("Sports Shoes", 89.99, "https://via.placeholder.com/300x200?text=Shoes", "Athletic running shoes", clothing));
            productRepository.save(new Product("Wool Sweater", 59.99, "https://via.placeholder.com/300x200?text=Sweater", "Warm wool sweater", clothing));

            productRepository.save(new Product("Java Programming", 39.99, "https://via.placeholder.com/300x200?text=JavaBook", "Complete guide to Java programming", books));
            productRepository.save(new Product("Spring Boot Guide", 34.99, "https://via.placeholder.com/300x200?text=SpringBoot", "Professional Spring Boot development", books));
            productRepository.save(new Product("Database Design", 44.99, "https://via.placeholder.com/300x200?text=Database", "Database design and normalization", books));
            productRepository.save(new Product("Web Development", 29.99, "https://via.placeholder.com/300x200?text=WebDev", "Modern web development techniques", books));
            productRepository.save(new Product("Clean Code", 49.99, "https://via.placeholder.com/300x200?text=CleanCode", "Writing clean and maintainable code", books));

            productRepository.save(new Product("Wooden Table", 299.99, "https://via.placeholder.com/300x200?text=Table", "Solid wooden dining table", furniture));
            productRepository.save(new Product("Office Chair", 179.99, "https://via.placeholder.com/300x200?text=Chair", "Ergonomic office chair", furniture));
            productRepository.save(new Product("Bookshelf", 129.99, "https://via.placeholder.com/300x200?text=Bookshelf", "5-tier wooden bookshelf", furniture));
            productRepository.save(new Product("Desk Lamp", 39.99, "https://via.placeholder.com/300x200?text=Lamp", "LED desk lamp with USB port", furniture));
            productRepository.save(new Product("Bed Frame", 449.99, "https://via.placeholder.com/300x200?text=Bed", "Queen size bed frame with storage", furniture));
    }
}
