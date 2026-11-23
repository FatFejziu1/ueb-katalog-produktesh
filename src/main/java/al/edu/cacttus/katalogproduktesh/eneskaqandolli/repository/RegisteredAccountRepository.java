package al.edu.cacttus.katalogproduktesh.eneskaqandolli.repository;

import al.edu.cacttus.katalogproduktesh.eneskaqandolli.domain.RegisteredAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RegisteredAccountRepository extends JpaRepository<RegisteredAccount, Long> {
    Optional<RegisteredAccount> findByUsername(String username);

    boolean existsByUsername(String username);
}
