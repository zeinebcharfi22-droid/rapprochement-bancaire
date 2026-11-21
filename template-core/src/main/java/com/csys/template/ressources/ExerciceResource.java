package com.csys.template.ressources;

import com.csys.template.dto.ContexteSessionDTO;
import com.csys.template.dto.ExerciceDTO;
import com.csys.template.service.ExerciceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.Collection;

/**
 * Expose les points d'entrée REST pour les exercices et pour le contexte
 * société/exercice conservé dans la session HTTP.
 */
@RestController
@RequestMapping("/api")
public class ExerciceResource {

    /** Journal utilisé pour suivre les requêtes REST reçues. */
    private final Logger log = LoggerFactory.getLogger(ExerciceResource.class);

    /** Couche métier qui consulte les exercices associés aux sociétés. */
    private final ExerciceService exerciceService;

    /**
     * Crée le contrôleur avec le service de consultation des exercices.
     *
     * @param exerciceService service métier des exercices
     */
    public ExerciceResource(ExerciceService exerciceService) {
        this.exerciceService = exerciceService;
    }

    /**
     * Renvoie les exercices rattachés à une société, du plus récent au plus ancien.
     *
     * @param codeSoc code de la société concernée
     * @return exercices disponibles pour cette société
     */
    @GetMapping("/societes/{codeSoc}/exercices")
    public Collection<ExerciceDTO> getExercicesBySociete(@PathVariable String codeSoc) {
        log.debug("REST request to get Exercices for Societe : {}", codeSoc);
        return exerciceService.findBySociete(codeSoc);
    }

    /**
     * Renvoie l'exercice marqué par défaut pour une société, s'il existe.
     *
     * @param codeSoc code de la société concernée
     * @return exercice par défaut, ou une réponse 404 s'il n'existe pas
     */
    @GetMapping("/societes/{codeSoc}/exercices/default")
    public ResponseEntity<ExerciceDTO> getDefaultExercice(@PathVariable String codeSoc) {
        log.debug("REST request to get default Exercice for Societe : {}", codeSoc);
        ExerciceDTO dto = exerciceService.findDefaultBySociete(codeSoc);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(dto);
    }

    /**
     * Enregistre en session les codes de société et d'exercice envoyés par le client.
     *
     * @param contexte choix reçu dans le corps JSON et validé avant traitement
     * @param session session HTTP où conserver le choix actif
     * @return le contexte enregistré
     */
    @PostMapping("/contexte")
    public ResponseEntity<ContexteSessionDTO> setContexte(@Valid @RequestBody ContexteSessionDTO contexte, HttpSession session) {
        log.debug("Setting session context : Societe={}, Exercice={}", contexte.getCodeSociete(), contexte.getCodeExercice());
        session.setAttribute("SOCIETE_ACTIVE", contexte.getCodeSociete());
        session.setAttribute("EXERCICE_ACTIF", contexte.getCodeExercice());
        return ResponseEntity.ok().body(contexte);
    }

    /**
     * Relit le contexte actif stocké en session.
     *
     * @param session session HTTP contenant éventuellement le choix actif
     * @return le contexte, ou une réponse 204 si l'un des deux codes manque
     */
    @GetMapping("/contexte")
    public ResponseEntity<ContexteSessionDTO> getContexte(HttpSession session) {
        String societe = (String) session.getAttribute("SOCIETE_ACTIVE");
        String exercice = (String) session.getAttribute("EXERCICE_ACTIF");

        if (societe == null || exercice == null) {
            return ResponseEntity.noContent().build();
        }

        ContexteSessionDTO dto = new ContexteSessionDTO(societe, exercice);
        return ResponseEntity.ok().body(dto);
    }
}
