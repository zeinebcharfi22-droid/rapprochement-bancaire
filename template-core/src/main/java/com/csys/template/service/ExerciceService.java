package com.csys.template.service;

import com.csys.template.domain.Exercice;
import com.csys.template.dto.ExerciceDTO;
import com.csys.template.factory.ExerciceFactory;
import com.csys.template.repository.ExerciceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * Applique la logique de consultation des exercices et convertit les entités
 * JPA en DTO destinés à l'API.
 */
@Service
@Transactional
public class ExerciceService {

    /** Journal du service, principalement utilisé pour tracer les consultations. */
    private final Logger log = LoggerFactory.getLogger(ExerciceService.class);

    /** Accès aux lignes exercice persistées en base. */
    private final ExerciceRepository exerciceRepository;

    /**
     * Crée le service avec le dépôt qui interroge les exercices en base.
     *
     * @param exerciceRepository dépôt des exercices
     */
    public ExerciceService(ExerciceRepository exerciceRepository) {
        this.exerciceRepository = exerciceRepository;
    }

    /**
     * Récupère les exercices d'une société dans l'ordre décroissant de leur code.
     *
     * @param codeSoc code de la société
     * @return exercices convertis en DTO
     */
    @Transactional(readOnly = true)
    public Collection<ExerciceDTO> findBySociete(String codeSoc) {
        log.debug("Request to get all Exercices for Societe: {}", codeSoc);
        List<Exercice> result = exerciceRepository.findByExercicePK_CodeSocOrderByExercicePK_ExerciceDesc(codeSoc);
        return ExerciceFactory.exerciceToExerciceDTOs(result);
    }

    /**
     * Recherche l'exercice signalé comme exercice par défaut pour une société.
     *
     * @param codeSoc code de la société
     * @return DTO de l'exercice par défaut, ou {@code null} si aucun n'est défini
     */
    @Transactional(readOnly = true)
    public ExerciceDTO findDefaultBySociete(String codeSoc) {
        log.debug("Request to get default Exercice for Societe: {}", codeSoc);
        Exercice defaultExercice = exerciceRepository.findByExercicePK_CodeSocAndDefaultExerciceIsTrue(codeSoc).orElse(null);
        return ExerciceFactory.exerciceToExerciceDTO(defaultExercice);
    }
}
