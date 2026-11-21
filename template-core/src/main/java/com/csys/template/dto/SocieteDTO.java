package com.csys.template.dto;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * Représentation échangeable d'une société, utilisée par les réponses REST.
 *
 * <p>Ce DTO évite d'exposer directement l'entité JPA et ses détails de
 * persistance au frontend.</p>
 */
public class SocieteDTO {

    /** Code société transmis dans les échanges avec le frontend. */
    @NotNull
    @Size(min = 1, max = 3)
    private String code;

    /** Nom utilisé pour identifier la société dans le formulaire. */
    @Size(max = 40)
    private String nom;

    /** Coordonnée de téléphone incluse dans les données de société. */
    @Size(max = 30)
    private String tel;

    /** Coordonnée de fax incluse dans les données de société. */
    @Size(max = 20)
    private String fax;

    /** Adresse postale de la société. */
    @Size(max = 255)
    private String adresse;

    /** Matricule fiscal de la société. */
    @Size(max = 20)
    private String matFisc;

    /** Matricule CNSS de la société. */
    @Size(max = 20)
    private String matCNSS;

    /** @return code identifiant la société */
    public String getCode() {
        return code;
    }

    /** Définit le code identifiant la société. */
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

    /** @return numéro de téléphone de la société */
    public String getTel() {
        return tel;
    }

    /** Définit le numéro de téléphone de la société. */
    public void setTel(String tel) {
        this.tel = tel;
    }

    /** @return numéro de fax de la société */
    public String getFax() {
        return fax;
    }

    /** Définit le numéro de fax de la société. */
    public void setFax(String fax) {
        this.fax = fax;
    }

    /** @return adresse de la société */
    public String getAdresse() {
        return adresse;
    }

    /** Définit l'adresse de la société. */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /** @return matricule fiscal de la société */
    public String getMatFisc() {
        return matFisc;
    }

    /** Définit le matricule fiscal de la société. */
    public void setMatFisc(String matFisc) {
        this.matFisc = matFisc;
    }

    /** @return matricule CNSS de la société */
    public String getMatCNSS() {
        return matCNSS;
    }

    /** Définit le matricule CNSS de la société. */
    public void setMatCNSS(String matCNSS) {
        this.matCNSS = matCNSS;
    }
}
