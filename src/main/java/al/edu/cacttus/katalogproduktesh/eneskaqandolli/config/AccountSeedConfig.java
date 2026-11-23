package al.edu.cacttus.katalogproduktesh.eneskaqandolli.config;

import al.edu.cacttus.katalogproduktesh.eneskaqandolli.domain.RegisteredAccount;
import al.edu.cacttus.katalogproduktesh.eneskaqandolli.repository.RegisteredAccountRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AccountSeedConfig {

    @Bean
    ApplicationRunner demoAccount(
            RegisteredAccountRepository accountRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (!accountRepository.existsByUsername("student")) {
                accountRepository.save(new RegisteredAccount(
                        "student", passwordEncoder.encode("produkte123")
                ));
            }
        };
    }
}
