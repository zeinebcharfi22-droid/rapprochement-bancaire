package com.csys.template.dto;

import java.util.Date;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Représentation JSON d'un exercice et de ses informations affichables.
 *
 * <p>Le code société et le code exercice identifient ensemble l'enregistrement;
 * les autres champs décrivent ses dates et son état.</p>
 */
public class ExerciceDTO {

    /** Code de la société qui possède l'exercice. */
    @NotNull
    @Size(min = 1, max = 3)
    private String codeSoc;

    /** Code identifiant l'exercice au sein de sa société. */
    @NotNull
    @Size(min = 1, max = 4)
    private String exercice;

    /** Date de début de l'exercice. */
    private Date dateD;
    /** Date de fin de l'exercice. */
    private Date dateF;
    /** Indique si l'exercice est proposé comme choix par défaut. */
    private boolean defaultExercice;
    /** Indique si l'exercice est clôturé. */
    private boolean cloturer;

    /** @return code de la société à laquelle appartient l'exercice */
    public String getCodeSoc() {
        return codeSoc;
    }

    /** Définit le code de la société associée à l'exercice. */
    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }

    /** @return code de l'exercice */
    public String getExercice() {
        return exercice;
    }

    /** Définit le code de l'exercice. */
    public void setExercice(String exercice) {
        this.exercice = exercice;
    }

    /** @return date de début de l'exercice */
    public Date getDateD() {
        return dateD;
    }

    /** Définit la date de début de l'exercice. */
    public void setDateD(Date dateD) {
        this.dateD = dateD;
    }

    /** @return date de fin de l'exercice */
    public Date getDateF() {
        return dateF;
    }

    /** Définit la date de fin de l'exercice. */
    public void setDateF(Date dateF) {
        this.dateF = dateF;
    }

    /** @return {@code true} si cet exercice est celui proposé par défaut */
    public boolean isDefaultExercice() {
        return defaultExercice;
    }

    /** Indique si cet exercice doit être proposé par défaut. */
    public void setDefaultExercice(boolean defaultExercice) {
        this.defaultExercice = defaultExercice;
    }

    /** @return {@code true} si l'exercice est clôturé */
    public boolean isCloturer() {
        return cloturer;
    }

    /** Définit l'état de clôture de l'exercice. */
    public void setCloturer(boolean cloturer) {
        this.cloturer = cloturer;
    }
}
