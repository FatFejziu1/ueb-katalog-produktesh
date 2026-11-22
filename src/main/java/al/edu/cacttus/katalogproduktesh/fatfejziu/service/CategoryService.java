package al.edu.cacttus.katalogproduktesh.fatfejziu.service;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Category;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.CategoryRepository;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public boolean deleteIfUnused(Long id) {
        Category category = findById(id);
        if (productRepository.existsByCategory_Id(id)) {
            return false;
        }
        categoryRepository.delete(category);
        return true;
    }
}
