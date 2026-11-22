package al.edu.cacttus.katalogproduktesh.armendkrasniqi.web.form;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Product;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ProductForm {

    @NotBlank(message = "Emri i produktit është i detyrueshëm.")
    @Size(max = 120, message = "Emri nuk mund të ketë më shumë se 120 karaktere.")
    private String name;

    @Size(max = 500, message = "Përshkrimi nuk mund të ketë më shumë se 500 karaktere.")
    private String description;

    @NotNull(message = "Çmimi është i detyrueshëm.")
    @DecimalMin(value = "0.01", message = "Çmimi duhet të jetë më i madh se zero.")
    @Digits(integer = 8, fraction = 2, message = "Përdor deri në 8 shifra dhe 2 shifra pas presjes.")
    private BigDecimal price;

    @NotNull(message = "Stoku është i detyrueshëm.")
    @Min(value = 0, message = "Stoku nuk mund të jetë negativ.")
    private Integer stock;

    @NotNull(message = "Zgjedh kategorinë.")
    private Long categoryId;

    public static ProductForm from(Product product) {
        ProductForm form = new ProductForm();
        form.setName(product.getName());
        form.setDescription(product.getDescription());
        form.setPrice(product.getPrice());
        form.setStock(product.getStock());
        form.setCategoryId(product.getCategory().getId());
        return form;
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

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
