package al.edu.cacttus.katalogproduktesh.fatfejziu.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Emri i produktit është i detyrueshëm.")
    @Size(max = 120, message = "Emri nuk mund të ketë më shumë se 120 karaktere.")
    @Column(nullable = false, length = 120)
    private String name;

    @Size(max = 500, message = "Përshkrimi nuk mund të ketë më shumë se 500 karaktere.")
    @Column(length = 500)
    private String description;

    @NotNull(message = "Çmimi është i detyrueshëm.")
    @DecimalMin(value = "0.01", message = "Çmimi duhet të jetë më i madh se zero.")
    @Digits(integer = 8, fraction = 2, message = "Përdor deri në 8 shifra dhe 2 shifra pas presjes.")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stoku është i detyrueshëm.")
    @Min(value = 0, message = "Stoku nuk mund të jetë negativ.")
    @Column(nullable = false)
    private Integer stock;

    @NotNull(message = "Zgjedhja e kategorisë është e detyrueshme.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
