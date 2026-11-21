package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Clé primaire composite d'un exercice : code société et code exercice.
 *
 * <p>JPA utilise cette classe embarquable pour identifier sans ambiguïté chaque
 * exercice dans sa société.</p>
 */
@Embeddable
public class ExercicePK implements Serializable {

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "CodeSoc")
    private String codeSoc;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "Exercice")
    private String exercice;

    /** Constructeur requis par JPA pour une clé embarquée. */
    public ExercicePK() {
    }

    /**
     * Crée une clé pour un exercice et sa société.
     *
     * @param codeSoc code de la société
     * @param exercice code de l'exercice
     */
    public ExercicePK(String codeSoc, String exercice) {
        this.codeSoc = codeSoc;
        this.exercice = exercice;
    }

    /** @return code de la société faisant partie de la clé */
    public String getCodeSoc() {
        return codeSoc;
    }

    /** Définit le code de la société faisant partie de la clé. */
    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }

    /** @return code de l'exercice faisant partie de la clé */
    public String getExercice() {
        return exercice;
    }

    /** Définit le code de l'exercice faisant partie de la clé. */
    public void setExercice(String exercice) {
        this.exercice = exercice;
    }

    /** Calcule un code de hachage à partir des deux éléments de la clé. */
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codeSoc != null ? codeSoc.hashCode() : 0);
        hash += (exercice != null ? exercice.hashCode() : 0);
        return hash;
    }

    /**
     * Compare les deux composantes de cette clé avec celles d'un autre objet.
     *
     * @param object objet à comparer
     * @return {@code true} si l'objet est une clé composée identique
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ExercicePK)) {
            return false;
        }
        ExercicePK other = (ExercicePK) object;
        if ((this.codeSoc == null && other.codeSoc != null) || 
            (this.codeSoc != null && !this.codeSoc.equals(other.codeSoc))) {
            return false;
        }
        if ((this.exercice == null && other.exercice != null) || 
            (this.exercice != null && !this.exercice.equals(other.exercice))) {
            return false;
        }
        return true;
    }

    /** Retourne les deux composantes de la clé sous forme lisible. */
    @Override
    public String toString() {
        return "com.csys.template.domain.ExercicePK[ codeSoc=" + codeSoc + ", exercice=" + exercice + " ]";
    }
}