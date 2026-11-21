package com.csys.template.repository;

import com.csys.template.domain.Societe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Fournit l'accès JPA à la table des sociétés.
 *
 * <p>Spring Data génère les opérations de lecture et d'écriture à partir de
 * {@link JpaRepository}; la clé d'une société est son code.</p>
 */
@Repository
public interface SocieteRepository extends JpaRepository<Societe, String> {
}
