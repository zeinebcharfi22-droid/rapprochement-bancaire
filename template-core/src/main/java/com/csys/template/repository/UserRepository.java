package com.csys.template.repository;

import com.csys.template.domain.User;
import java.lang.String;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
/**
 * Fournit l'accès JPA aux comptes utilisés par l'authentification.
 *
 * <p>Les opérations CRUD sont fournies par {@link JpaRepository}; la méthode
 * dérivée permet au service de sécurité de rechercher un compte par login.</p>
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    /**
     * Recherche un compte à partir de son nom d'utilisateur.
     *
     * @param username login à rechercher
     * @return compte trouvé, ou {@link Optional#empty()} si aucun compte ne correspond
     */
    Optional<User> findOneByUsername(String username);
}
