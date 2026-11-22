package al.edu.cacttus.katalogproduktesh.armendkrasniqi.web;

import al.edu.cacttus.katalogproduktesh.fatfejziu.domain.Category;
import al.edu.cacttus.katalogproduktesh.fatfejziu.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "armendkrasniqi/category/list";
    }

    @GetMapping("/categories/new")
    public String newForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("formTitle", "Kategori e re");
        return "armendkrasniqi/category/form";
    }

    @PostMapping("/categories")
    public String create(@Valid @ModelAttribute("category") Category category,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Kategori e re");
            return "armendkrasniqi/category/form";
        }
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("successMessage", "Kategoria u krijua me sukses.");
        return "redirect:/categories";
    }

    @GetMapping("/categories/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.findById(id));
        model.addAttribute("formTitle", "Ndrysho kategorinë");
        return "armendkrasniqi/category/form";
    }

    @PostMapping("/categories/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("category") Category category,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            category.setId(id);
            model.addAttribute("formTitle", "Ndrysho kategorinë");
            return "armendkrasniqi/category/form";
        }
        category.setId(id);
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("successMessage", "Kategoria u ndryshua me sukses.");
        return "redirect:/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (categoryService.deleteIfUnused(id)) {
            redirectAttributes.addFlashAttribute("successMessage", "Kategoria u fshi me sukses.");
        } else {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Kategoria nuk mund të fshihet sepse ka produkte të lidhura."
            );
        }
        return "redirect:/categories";
    }
}
