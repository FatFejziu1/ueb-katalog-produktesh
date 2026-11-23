package al.edu.cacttus.katalogproduktesh.eneskaqandolli.service;

import al.edu.cacttus.katalogproduktesh.eneskaqandolli.domain.RegisteredAccount;
import al.edu.cacttus.katalogproduktesh.eneskaqandolli.repository.RegisteredAccountRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final RegisteredAccountRepository accountRepository;

    public DatabaseUserDetailsService(RegisteredAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        RegisteredAccount account = accountRepository.findByUsername(username.trim().toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new UsernameNotFoundException("Llogaria nuk u gjet."));

        return User.withUsername(account.getUsername())
                .password(account.getPasswordHash())
                .authorities("ROLE_USER")
                .build();
    }
}
