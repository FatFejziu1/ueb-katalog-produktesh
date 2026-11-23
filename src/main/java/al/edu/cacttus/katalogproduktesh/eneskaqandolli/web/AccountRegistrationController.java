package al.edu.cacttus.katalogproduktesh.eneskaqandolli.web;

import al.edu.cacttus.katalogproduktesh.eneskaqandolli.service.AccountRegistrationService;
import al.edu.cacttus.katalogproduktesh.eneskaqandolli.service.UsernameAlreadyExistsException;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AccountRegistrationController {

    private final AccountRegistrationService registrationService;

    public AccountRegistrationController(AccountRegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/signup")
    public String signupForm(Model model, Authentication authentication) {
        if (isAuthenticated(authentication)) {
            return "redirect:/products";
        }
        model.addAttribute("registrationForm", new AccountRegistrationForm());
        return "eneskaqandolli/signup";
    }

    @PostMapping("/signup")
    public String register(
            @Valid @ModelAttribute("registrationForm") AccountRegistrationForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes,
            Authentication authentication
    ) {
        if (isAuthenticated(authentication)) {
            return "redirect:/products";
        }

        if (form.getUsername() != null) {
            form.setUsername(form.getUsername().trim());
            if (registrationService.usernameExists(form.getUsername())) {
                bindingResult.addError(new FieldError(
                        "registrationForm", "username", form.getUsername(), false, null, null,
                        "Ky emër përdoruesi është i zënë."
                ));
            }
        }
        if (form.getPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.addError(new FieldError(
                    "registrationForm", "confirmPassword", null, false, null, null,
                    "Fjalëkalimet nuk përputhen."
            ));
        }

        if (bindingResult.hasErrors()) {
            return "eneskaqandolli/signup";
        }

        try {
            registrationService.register(form.getUsername(), form.getPassword());
        } catch (UsernameAlreadyExistsException exception) {
            bindingResult.addError(new FieldError(
                    "registrationForm", "username", form.getUsername(), false, null, null,
                    "Ky emër përdoruesi është i zënë."
            ));
            return "eneskaqandolli/signup";
        }

        redirectAttributes.addFlashAttribute("registeredMessage", "Llogaria u krijua. Tani mund të kyçesh.");
        return "redirect:/login";
    }

    private boolean isAuthenticated(Authentication authentication) {
        return authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal());
    }
}
