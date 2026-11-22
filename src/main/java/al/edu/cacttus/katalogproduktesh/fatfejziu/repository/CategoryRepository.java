package al.edu.cacttus.katalogproduktesh.fatfejziu.repository;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByOrderByNameAsc();
}
