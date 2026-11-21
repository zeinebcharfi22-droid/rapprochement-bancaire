package com.csys.template.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Transport JSON du choix de société et d'exercice associé à une session.
 *
 * <p>Les contraintes valident la présence et la longueur des deux codes reçus
 * par l'API.</p>
 */
public class ContexteSessionDTO {

    /** Code de société conservé dans le contexte de session. */
    @NotNull
    @Size(min = 1, max = 3)
    private String codeSociete;

    /** Code d'exercice conservé dans le contexte de session. */
    @NotNull
    @Size(min = 1, max = 4)
    private String codeExercice;

    /** Construit un DTO vide, notamment pour la désérialisation JSON. */
    public ContexteSessionDTO() {
    }

    /**
     * Construit un contexte déjà renseigné.
     *
     * @param codeSociete code de la société sélectionnée
     * @param codeExercice code de l'exercice sélectionné
     */
    public ContexteSessionDTO(String codeSociete, String codeExercice) {
        this.codeSociete = codeSociete;
        this.codeExercice = codeExercice;
    }

    /** @return code de la société sélectionnée */
    public String getCodeSociete() {
        return codeSociete;
    }

    /** Définit le code de la société sélectionnée. */
    public void setCodeSociete(String codeSociete) {
        this.codeSociete = codeSociete;
    }

    /** @return code de l'exercice sélectionné */
    public String getCodeExercice() {
        return codeExercice;
    }

    /** Définit le code de l'exercice sélectionné. */
    public void setCodeExercice(String codeExercice) {
        this.codeExercice = codeExercice;
    }
}
