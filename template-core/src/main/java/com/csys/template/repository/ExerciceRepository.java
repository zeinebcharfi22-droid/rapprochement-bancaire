package com.csys.template.repository;

import com.csys.template.domain.Exercice;
import com.csys.template.domain.ExercicePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Fournit l'accès JPA aux exercices.
 *
 * <p>Un exercice est identifié par la clé composée société/exercice; Spring Data
 * construit les requêtes déclarées ci-dessous à partir de leurs noms.</p>
 */
@Repository
public interface ExerciceRepository extends JpaRepository<Exercice, ExercicePK> {

    /**
     * Recherche les exercices d'une société et les trie par code décroissant.
     *
     * @param codeSoc code de la société
     * @return exercices correspondants, du code le plus élevé au plus faible
     */
    List<Exercice> findByExercicePK_CodeSocOrderByExercicePK_ExerciceDesc(String codeSoc);

    /**
     * Recherche l'exercice marqué par défaut pour une société.
     *
     * @param codeSoc code de la société
     * @return exercice par défaut s'il existe
     */
    Optional<Exercice> findByExercicePK_CodeSocAndDefaultExerciceIsTrue(String codeSoc);
}
