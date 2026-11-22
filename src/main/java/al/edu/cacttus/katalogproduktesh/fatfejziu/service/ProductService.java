package al.edu.cacttus.katalogproduktesh.fatfejziu.service;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Category;
import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Product;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    public List<Product> findAll() {
        return productRepository.findAllByOrderByNameAsc();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Product save(Product product, String name, String description, BigDecimal price, Integer stock, Long categoryId) {
        Category category = categoryService.findById(categoryId);
        product.setName(name.trim());
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        return productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.delete(findById(id));
    }
}
