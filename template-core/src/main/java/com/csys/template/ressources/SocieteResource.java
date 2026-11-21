package com.csys.template.ressources;

import com.csys.template.dto.SocieteDTO;
import com.csys.template.service.SocieteService;
import com.csys.template.util.RestPreconditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

/**
 * Expose les points d'entrée REST utilisés pour consulter les sociétés.
 *
 * <p>Les données renvoyées au frontend passent d'abord par le service, qui
 * transforme les entités de la base en DTO.</p>
 */
@RestController
@RequestMapping("/api")
public class SocieteResource {

    /** Journal utilisé pour suivre les requêtes REST reçues. */
    private final Logger log = LoggerFactory.getLogger(SocieteResource.class);

    /** Couche métier qui lit et convertit les sociétés. */
    private final SocieteService societeService;

    /**
     * Crée le contrôleur avec le service chargé de lire les sociétés.
     *
     * @param societeService service métier des sociétés
     */
    public SocieteResource(SocieteService societeService) {
        this.societeService = societeService;
    }

    /**
     * Renvoie les sociétés disponibles pour remplir la liste de sélection.
     *
     * @return sociétés sous forme de DTO
     */
    @GetMapping("/societes")
    public Collection<SocieteDTO> getAllSocietes() {
        log.debug("REST request to get all Societes");
        return societeService.findAll();
    }

    /**
     * Recherche une société à partir de son code.
     *
     * @param code code de la société à rechercher
     * @return la société trouvée, ou une erreur si elle n'existe pas
     */
    @GetMapping("/societes/{code}")
    public ResponseEntity<SocieteDTO> getSociete(@PathVariable String code) {
        log.debug("REST request to get Societe : {}", code);
        SocieteDTO dto = societeService.findOne(code);
        RestPreconditions.checkFound(dto, "societe.NotFound");
        return ResponseEntity.ok().body(dto);
    }
}
