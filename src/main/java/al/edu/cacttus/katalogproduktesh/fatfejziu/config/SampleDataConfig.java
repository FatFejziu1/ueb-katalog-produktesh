package al.edu.cacttus.katalogproduktesh.fatfejziu.config;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Category;
import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Product;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.CategoryRepository;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.ProductRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class SampleDataConfig {

    @Bean
    ApplicationRunner sampleData(CategoryRepository categoryRepository, ProductRepository productRepository) {
        return args -> {
            if (categoryRepository.count() > 0) {
                return;
            }

            Category computers = new Category();
            computers.setName("Kompjuterë");
            computers.setDescription("Kompjuterë dhe pajisje kompjuterike.");

            Category peripherals = new Category();
            peripherals.setName("Periferikë");
            peripherals.setDescription("Pajisje shtesë për kompjuterë.");

            categoryRepository.saveAll(List.of(computers, peripherals));

            Product laptop = new Product();
            laptop.setName("Laptop demonstrues");
            laptop.setDescription("Produkt shembull për demonstrimin e katalogut.");
            laptop.setPrice(new BigDecimal("799.99"));
            laptop.setStock(5);
            laptop.setCategory(computers);

            Product mouse = new Product();
            mouse.setName("Mi demonstrues");
            mouse.setDescription("Produkt shembull në kategorinë e periferikëve.");
            mouse.setPrice(new BigDecimal("19.99"));
            mouse.setStock(20);
            mouse.setCategory(peripherals);

            productRepository.saveAll(List.of(laptop, mouse));
        };
    }
}
