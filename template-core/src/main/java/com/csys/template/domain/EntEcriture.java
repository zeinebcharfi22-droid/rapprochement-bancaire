package com.csys.template.domain;

import java.io.Serializable;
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
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "Ent_Ecriture", schema = "dbo")
public class EntEcriture implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private EntEcriturePK id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CodeSoc", referencedColumnName = "Code", nullable = false,
            insertable = false, updatable = false)
    private Societe societe;

    @NotNull
    @Column(name = "Montant", nullable = false, precision = 18, scale = 3)
    private BigDecimal montant;

    @NotNull
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Date_Creation", nullable = false)
    private Date dateCreation;

    @NotNull
    @Column(name = "User_Creation", nullable = false, length = 50)
    private String userCreation;

    @NotNull
    @Column(name = "CodEcr_Red", nullable = false, length = 7)
    private String codEcrRed;

    @NotNull
    @Column(name = "NatEcr", nullable = false, length = 1)
    private String natEcr;

    @NotNull
    @Column(name = "Observ", nullable = false, length = 500)
    private String observ;

    @Column(name = "Compteur", insertable = false, updatable = false)
    private Long compteur;

    @NotNull
    @Column(name = "codRap", nullable = false, length = 5)
    private String codRap;

    public EntEcriture() {
    }

    public EntEcriturePK getId() {
        return id;
    }

    public void setId(EntEcriturePK id) {
        this.id = id;
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    public Date getDatMvt() {
        return id == null ? null : id.getDatMvt();
    }

    public void setDatMvt(Date datMvt) {
        if (id == null) id = new EntEcriturePK();
        id.setDatMvt(datMvt);
    }

    public String getCodJou() {
        return id == null ? null : id.getCodJou();
    }

    public void setCodJou(String codJou) {
        if (id == null) id = new EntEcriturePK();
        id.setCodJou(codJou);
    }

    public String getCodEcr() {
        return id == null ? null : id.getCodEcr();
    }

    public void setCodEcr(String codEcr) {
        if (id == null) id = new EntEcriturePK();
        id.setCodEcr(codEcr);
    }

    public String getCodeSoc() {
        return id == null ? null : id.getCodeSoc();
    }

    public void setCodeSoc(String codeSoc) {
        if (id == null) id = new EntEcriturePK();
        id.setCodeSoc(codeSoc);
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
