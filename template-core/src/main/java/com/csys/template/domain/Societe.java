package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Entité JPA associée à la table {@code dbo.Societe}.
 *
 * <p>Le code est la clé primaire; le nom est notamment utilisé pour présenter
 * la société dans le formulaire de sélection.</p>
 */
@Entity
@Table(name = "Societe")
public class Societe implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 3)
    @Column(name = "Code")
    private String code;

    @Size(max = 40)
    @Column(name = "Nom")
    private String nom;

    @Size(max = 30)
    @Column(name = "Tel")
    private String tel;

    @Size(max = 20)
    @Column(name = "Fax")
    private String fax;

    @Size(max = 255)
    @Column(name = "Adresse")
    private String adresse;

    @Size(max = 20)
    @Column(name = "MatFisc")
    private String matFisc;

    @Size(max = 20)
    @Column(name = "MatCNSS")
    private String matCNSS;

    /** Constructeur requis par JPA. */
    public Societe() {
    }

    /**
     * Crée une référence de société à partir de sa clé.
     *
     * @param code code identifiant la société
     */
    public Societe(String code) {
        this.code = code;
    }

    /**
     * Crée une société avec sa clé et son nom d'affichage.
     *
     * @param code code identifiant la société
     * @param nom nom affiché de la société
     */
    public Societe(String code, String nom) {
        this.code = code;
        this.nom = nom;
    }

    /** @return code utilisé comme clé primaire */
    public String getCode() {
        return code;
    }

    /** Définit le code de la société. */
    public void setCode(String code) {
        this.code = code;
    }

    /** @return nom affiché de la société */
    public String getNom() {
        return nom;
    }

    /** Définit le nom affiché de la société. */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /** @return numéro de téléphone */
    public String getTel() {
        return tel;
    }

    /** Définit le numéro de téléphone. */
    public void setTel(String tel) {
        this.tel = tel;
    }

    /** @return numéro de fax */
    public String getFax() {
        return fax;
    }

    /** Définit le numéro de fax. */
    public void setFax(String fax) {
        this.fax = fax;
    }

    /** @return adresse postale */
    public String getAdresse() {
        return adresse;
    }

    /** Définit l'adresse postale. */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /** @return matricule fiscal */
    public String getMatFisc() {
        return matFisc;
    }

    /** Définit le matricule fiscal. */
    public void setMatFisc(String matFisc) {
        this.matFisc = matFisc;
    }

    /** @return matricule CNSS */
    public String getMatCNSS() {
        return matCNSS;
    }

    /** Définit le matricule CNSS. */
    public void setMatCNSS(String matCNSS) {
        this.matCNSS = matCNSS;
    }

    @Override
    public int hashCode() {
        // L'identifiant de la société est également la base de son code de hachage.
        return (code != null ? code.hashCode() : 0);
    }

    /**
     * Compare deux sociétés par leur clé primaire.
     *
     * @param object objet à comparer
     * @return {@code true} si l'objet est une société de même code
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Societe)) {
            return false;
        }
        Societe other = (Societe) object;
        if ((this.code == null && other.code != null) || (this.code != null && !this.code.equals(other.code))) {
            return false;
        }
        return true;
    }

    /**
     * Retourne une représentation concise utile aux journaux.
     *
     * @return nom de l'entité et code société
     */
    @Override
    public String toString() {
        return "com.csys.template.domain.Societe[ code=" + code + " ]";
    }
}
