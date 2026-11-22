package al.edu.cacttus.katalogproduktesh.fatfejziu.repository;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @EntityGraph(attributePaths = "category")
    List<Product> findAllByOrderByNameAsc();

    boolean existsByCategory_Id(Long categoryId);
}
