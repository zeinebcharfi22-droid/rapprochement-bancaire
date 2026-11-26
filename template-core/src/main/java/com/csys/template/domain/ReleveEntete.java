package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.EmbeddedId;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "Releve_Entete", schema = "dbo")
public class ReleveEntete implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private ReleveEntetePK id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Date_Inject")
    private Date dateInject;

    @NotNull
    @Column(name = "NumCpt", nullable = false, length = 10)
    private String numCpt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Mois_Inject")
    private Date moisInject;

    @NotNull
    @Column(name = "Solde", nullable = false, precision = 18, scale = 3)
    private BigDecimal solde;

    @Column(name = "User_Inject", length = 10)
    private String userInject;

    @Column(name = "sd", nullable = false)
    private boolean sd;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "date_du")
    private Date dateDu;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "date_au")
    private Date dateAu;

    @NotNull
    @Column(name = "CodeTier", nullable = false, length = 10)
    private String codeTier;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CodeSoc", referencedColumnName = "Code", nullable = false,
            insertable = false, updatable = false)
    private Societe societe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "NumCpt", referencedColumnName = "numCompteB", nullable = false,
                insertable = false, updatable = false),
        @JoinColumn(name = "CodeSoc", referencedColumnName = "CodeSoc", nullable = false,
                insertable = false, updatable = false)
    })
    private CompteBancaire compteBancaire;

    public ReleveEntete() {
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    public CompteBancaire getCompteBancaire() {
        return compteBancaire;
    }

    public void setCompteBancaire(CompteBancaire compteBancaire) {
        this.compteBancaire = compteBancaire;
    }

    public ReleveEntetePK getId() {
        return id;
    }

    public void setId(ReleveEntetePK id) {
        this.id = id;
    }

    public String getCodeInject() {
        return id == null ? null : id.getCodeInject();
    }

    public void setCodeInject(String codeInject) {
        if (id == null) id = new ReleveEntetePK();
        id.setCodeInject(codeInject);
    }

    public String getCodeSoc() {
        return id == null ? null : id.getCodeSoc();
    }

    public void setCodeSoc(String codeSoc) {
        if (id == null) id = new ReleveEntetePK();
        id.setCodeSoc(codeSoc);
    }

    public Date getDateInject() {
        return dateInject;
    }

    public void setDateInject(Date dateInject) {
        this.dateInject = dateInject;
    }
    public String getNumCpt() {
        return numCpt;
    }

    public void setNumCpt(String numCpt) {
        this.numCpt = numCpt;
    }
    public Date getMoisInject() {
        return moisInject;
    }

    public void setMoisInject(Date moisInject) {
        this.moisInject = moisInject;
    }
    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }
    public String getUserInject() {
        return userInject;
    }

    public void setUserInject(String userInject) {
        this.userInject = userInject;
    }
    public boolean isSd() {
        return sd;
    }

    public void setSd(boolean sd) {
        this.sd = sd;
    }
    public Date getDateDu() {
        return dateDu;
    }

    public void setDateDu(Date dateDu) {
        this.dateDu = dateDu;
    }
    public Date getDateAu() {
        return dateAu;
    }

    public void setDateAu(Date dateAu) {
        this.dateAu = dateAu;
    }
    public String getCodeTier() {
        return codeTier;
    }

    public void setCodeTier(String codeTier) {
        this.codeTier = codeTier;
    }
}
