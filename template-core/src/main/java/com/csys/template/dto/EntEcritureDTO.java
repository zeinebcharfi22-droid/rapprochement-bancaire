package com.csys.template.dto;

import java.util.Date;
import java.math.BigDecimal;

public class EntEcritureDTO {

    private Date datMvt;
    private String codJou;
    private String codEcr;
    private String codeSoc;
    private BigDecimal montant;
    private Date dateCreation;
    private String userCreation;
    private String codEcrRed;
    private String natEcr;
    private String observ;
    private Long compteur;
    private String codRap;

    public Date getDatMvt() {
        return datMvt;
    }

    public void setDatMvt(Date datMvt) {
        this.datMvt = datMvt;
    }
    public String getCodJou() {
        return codJou;
    }

    public void setCodJou(String codJou) {
        this.codJou = codJou;
    }
    public String getCodEcr() {
        return codEcr;
    }

    public void setCodEcr(String codEcr) {
        this.codEcr = codEcr;
    }
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }
    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }
    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
    public String getUserCreation() {
        return userCreation;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }
    public String getCodEcrRed() {
        return codEcrRed;
    }

    public void setCodEcrRed(String codEcrRed) {
        this.codEcrRed = codEcrRed;
    }
    public String getNatEcr() {
        return natEcr;
    }

    public void setNatEcr(String natEcr) {
        this.natEcr = natEcr;
    }
    public String getObserv() {
        return observ;
    }

    public void setObserv(String observ) {
        this.observ = observ;
    }
    public Long getCompteur() {
        return compteur;
    }

    public void setCompteur(Long compteur) {
        this.compteur = compteur;
    }
    public String getCodRap() {
        return codRap;
    }

    public void setCodRap(String codRap) {
        this.codRap = codRap;
    }
}
