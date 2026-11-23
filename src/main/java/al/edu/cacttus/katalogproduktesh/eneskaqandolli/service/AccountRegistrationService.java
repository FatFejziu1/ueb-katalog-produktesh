package al.edu.cacttus.katalogproduktesh.eneskaqandolli.service;

import al.edu.cacttus.katalogproduktesh.eneskaqandolli.domain.RegisteredAccount;
import al.edu.cacttus.katalogproduktesh.eneskaqandolli.repository.RegisteredAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AccountRegistrationService {

    private final RegisteredAccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountRegistrationService(
            RegisteredAccountRepository accountRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean usernameExists(String username) {
        return accountRepository.existsByUsername(normalize(username));
    }

    public RegisteredAccount register(String username, String rawPassword) {
        String normalizedUsername = normalize(username);
        if (accountRepository.existsByUsername(normalizedUsername)) {
            throw new UsernameAlreadyExistsException();
        }
        return accountRepository.saveAndFlush(
                new RegisteredAccount(normalizedUsername, passwordEncoder.encode(rawPassword))
        );
    }

    private String normalize(String username) {
        return username.trim().toLowerCase(Locale.ROOT);
    }
}
