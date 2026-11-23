package al.edu.cacttus.katalogproduktesh.eneskaqandolli.service;

public class UsernameAlreadyExistsException extends RuntimeException {

    public UsernameAlreadyExistsException() {
        super("Emri i përdoruesit është i zënë.");
    }
}
