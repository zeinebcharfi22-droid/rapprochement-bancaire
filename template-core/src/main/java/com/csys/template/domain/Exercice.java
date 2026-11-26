package com.csys.template.domain;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

/**
 * Entité JPA associée à la table {@code dbo.Exercice}.
 *
 * <p>Chaque enregistrement est identifié par le couple société/exercice; les
 * autres attributs indiquent les dates et l'état de l'exercice.</p>
 */
@Entity
@Table(name = "Exercice")
public class Exercice implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    protected ExercicePK exercicePK;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CodeSoc", referencedColumnName = "Code", nullable = false,
            insertable = false, updatable = false)
    private Societe societe;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DateD")
    private Date dateD;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DateF")
    private Date dateF;

    @Basic(optional = false)
    @NotNull
    @Column(name = "[Default]")
    private boolean defaultExercice;

    @Basic(optional = false)
    @NotNull
    @Column(name = "Cloturer")
    private boolean cloturer;

    /** Constructeur requis par JPA. */
    public Exercice() {
    }

    /**
     * Crée une entité à partir de sa clé composée.
     *
     * @param exercicePK clé société/exercice
     */
    public Exercice(ExercicePK exercicePK) {
        this.exercicePK = exercicePK;
    }

    /**
     * Crée un exercice pour le code d'une société et le code d'exercice fournis.
     *
     * @param codeSoc code de la société
     * @param exercice code de l'exercice
     */
    public Exercice(String codeSoc, String exercice) {
        this.exercicePK = new ExercicePK(codeSoc, exercice);
    }

    /** @return clé composée société/exercice */
    public ExercicePK getExercicePK() {
        return exercicePK;
    }

    /** Définit la clé composée société/exercice. */
    public void setExercicePK(ExercicePK exercicePK) {
        this.exercicePK = exercicePK;
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    /** @return date de début */
    public Date getDateD() {
        return dateD;
    }

    /** Définit la date de début. */
    public void setDateD(Date dateD) {
        this.dateD = dateD;
    }

    /** @return date de fin */
    public Date getDateF() {
        return dateF;
    }

    /** Définit la date de fin. */
    public void setDateF(Date dateF) {
        this.dateF = dateF;
    }

    /** @return {@code true} si l'exercice est proposé par défaut */
    public boolean isDefaultExercice() {
        return defaultExercice;
    }

    /** Définit si l'exercice est proposé par défaut. */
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

    /** Calcule le code de hachage à partir de la clé composée. */
    @Override
    public int hashCode() {
        return (exercicePK != null ? exercicePK.hashCode() : 0);
    }

    /**
     * Compare deux exercices à partir de leur clé composée.
     *
     * @param object objet à comparer
     * @return {@code true} si les deux objets ont la même clé
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Exercice)) {
            return false;
        }
        Exercice other = (Exercice) object;
        if ((this.exercicePK == null && other.exercicePK != null) || (this.exercicePK != null && !this.exercicePK.equals(other.exercicePK))) {
            return false;
        }
        return true;
    }

    /** Retourne une représentation concise de l'exercice pour les journaux. */
    @Override
    public String toString() {
        return "com.csys.template.domain.Exercice[ exercicePK=" + exercicePK + " ]";
    }
}
