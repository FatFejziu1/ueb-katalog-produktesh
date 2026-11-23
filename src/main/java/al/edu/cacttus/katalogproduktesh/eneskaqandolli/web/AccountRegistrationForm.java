package al.edu.cacttus.katalogproduktesh.eneskaqandolli.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AccountRegistrationForm {

    @NotBlank(message = "Emri i përdoruesit është i detyrueshëm.")
    @Size(min = 3, max = 30, message = "Emri duhet të ketë 3 deri në 30 karaktere.")
    @Pattern(regexp = "^[A-Za-z0-9._-]+$", message = "Përdor vetëm shkronja, numra, pikë, _ ose -.")
    private String username;

    @NotBlank(message = "Fjalëkalimi është i detyrueshëm.")
    @Size(min = 8, max = 72, message = "Fjalëkalimi duhet të ketë 8 deri në 72 karaktere.")
    private String password;

    @NotBlank(message = "Përsërite fjalëkalimin.")
    private String confirmPassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
