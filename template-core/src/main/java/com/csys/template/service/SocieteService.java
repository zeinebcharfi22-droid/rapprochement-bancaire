package com.csys.template.service;

import com.csys.template.domain.Societe;
import com.csys.template.dto.SocieteDTO;
import com.csys.template.factory.SocieteFactory;
import com.csys.template.repository.SocieteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

/**
 * Applique la logique de consultation des sociétés et convertit les entités
 * persistées en objets adaptés à l'API.
 */
@Service
@Transactional
public class SocieteService {

    /** Journal du service, principalement utilisé pour tracer les consultations. */
    private final Logger log = LoggerFactory.getLogger(SocieteService.class);

    /** Accès aux lignes société persistées en base. */
    private final SocieteRepository societeRepository;

    /**
     * Crée le service avec le dépôt qui accède aux sociétés en base.
     *
     * @param societeRepository dépôt de sociétés
     */
    public SocieteService(SocieteRepository societeRepository) {
        this.societeRepository = societeRepository;
    }

    /**
     * Récupère toutes les sociétés puis convertit chaque résultat en DTO.
     *
     * @return sociétés disponibles pour le formulaire
     */
    @Transactional(readOnly = true)
    public Collection<SocieteDTO> findAll() {
        log.debug("Request to get all Societes");
        Collection<Societe> societes = societeRepository.findAll();
        return SocieteFactory.societeToSocieteDTOs(societes);
    }

    /**
     * Recherche une société par sa clé primaire et prépare sa représentation API.
     *
     * @param code code de la société
     * @return DTO de la société, ou {@code null} si elle n'existe pas
     */
    @Transactional(readOnly = true)
    public SocieteDTO findOne(String code) {
        log.debug("Request to get Societe: {}", code);
        Societe societe = societeRepository.findById(code).orElse(null);
        return SocieteFactory.societeToSocieteDTO(societe);
    }
}
