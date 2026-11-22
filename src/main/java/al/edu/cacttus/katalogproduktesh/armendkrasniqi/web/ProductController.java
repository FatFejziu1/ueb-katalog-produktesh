package al.edu.cacttus.katalogproduktesh.armendkrasniqi.web;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Product;
import al.edu.cacttus.katalogproduktesh.fatfejziu.repository.CategoryRepository;
import al.edu.cacttus.katalogproduktesh.fatfejziu.service.ProductService;
import al.edu.cacttus.katalogproduktesh.armendkrasniqi.web.form.ProductForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class ProductController {

    private final ProductService productService;
    private final CategoryRepository categoryRepository;

    public ProductController(ProductService productService, CategoryRepository categoryRepository) {
        this.productService = productService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/products")
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "armendkrasniqi/product/list";
    }

    @GetMapping("/products/new")
    public String newForm(Model model) {
        model.addAttribute("productForm", new ProductForm());
        model.addAttribute("productId", null);
        model.addAttribute("formTitle", "Produkt i ri");
        addCategories(model);
        return "armendkrasniqi/product/form";
    }

    @PostMapping("/products")
    public String create(@Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (!validateForm(form, bindingResult, model)) {
            model.addAttribute("formTitle", "Produkt i ri");
            return "armendkrasniqi/product/form";
        }
        productService.save(
                new Product(), form.getName(), form.getDescription(), form.getPrice(), form.getStock(), form.getCategoryId()
        );
        redirectAttributes.addFlashAttribute("successMessage", "Produkti u krijua me sukses.");
        return "redirect:/products";
    }

    @GetMapping("/products/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("productForm", ProductForm.from(productService.findById(id)));
        model.addAttribute("productId", id);
        model.addAttribute("formTitle", "Ndrysho produktin");
        addCategories(model);
        return "armendkrasniqi/product/form";
    }

    @PostMapping("/products/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        Product product = productService.findById(id);
        if (!validateForm(form, bindingResult, model)) {
            model.addAttribute("productId", id);
            model.addAttribute("formTitle", "Ndrysho produktin");
            return "armendkrasniqi/product/form";
        }
        productService.save(
                product, form.getName(), form.getDescription(), form.getPrice(), form.getStock(), form.getCategoryId()
        );
        redirectAttributes.addFlashAttribute("successMessage", "Produkti u ndryshua me sukses.");
        return "redirect:/products";
    }

    @PostMapping("/products/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        productService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Produkti u fshi me sukses.");
        return "redirect:/products";
    }

    private boolean validateForm(ProductForm form, BindingResult bindingResult, Model model) {
        boolean categoryExists = form.getCategoryId() != null
                && categoryRepository.existsById(form.getCategoryId());
        if (form.getCategoryId() != null && !categoryExists) {
            bindingResult.addError(new FieldError(
                    "productForm", "categoryId", form.getCategoryId(), false, null, null,
                    "Kategoria e zgjedhur nuk ekziston."
            ));
        }
        addCategories(model);
        return !bindingResult.hasErrors();
    }

    private void addCategories(Model model) {
        var categories = categoryRepository.findAllByOrderByNameAsc();
        if (categories.isEmpty()) {
            model.addAttribute("categoryError", "Krijo së paku një kategori para se të regjistrosh produkt.");
        }
        model.addAttribute("categories", categories);
    }
}
