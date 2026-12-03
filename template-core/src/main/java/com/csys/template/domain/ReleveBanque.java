package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "Releve_Banque", schema = "dbo")
@IdClass(ReleveBanquePK.class)
public class ReleveBanque implements Serializable {

    private static final long serialVersionUID = 1L;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "Date")
    private Date date;

    @Column(name = "Mode_P", length = 50)
    private String modeP;

    @Column(name = "Montant", precision = 18, scale = 3)
    private BigDecimal montant;

    @NotNull
    @Column(name = "Rap", nullable = false, length = 6)
    private String rap;

    @NotNull
    @Column(name = "NumCpt", nullable = false, length = 10)
    private String numCpt;

    @NotNull
    @Column(name = "Exercice", nullable = false, length = 4)
    private String exercice;

    @NotNull
    @Column(name = "CptBan", nullable = false, length = 20)
    private String cptBan;

    @Column(name = "Reference", length = 50)
    private String reference;

    @NotNull
    @Column(name = "TypMvt", nullable = false, length = 1)
    private String typMvt;

    @Column(name = "Lettre", length = 10)
    private String lettre;

    @NotNull
    @Column(name = "NatLet", nullable = false, length = 1)
    private String natLet;

    @NotNull
    @Column(name = "TypeLet", nullable = false, length = 1)
    private String typeLet;

    @Column(name = "Sens", length = 1, insertable = false, updatable = false)
    private String sens;

    @NotNull
    @Column(name = "libelle", nullable = false, length = 300)
    private String libelle;

    @Id
    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    @NotNull
    @Column(name = "Code_Inject", nullable = false, length = 10)
    private String codeInject;

    @Column(name = "isfraisBanc", nullable = false)
    private boolean isfraisBanc;

    @NotNull
    @Column(name = "UserName", nullable = false, length = 10)
    private String userName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code", nullable = false, precision = 18, scale = 0)
    private Long code;

    @NotNull
    @Column(name = "NumVir", nullable = false, length = 10)
    private String numVir;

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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "Code_Inject", referencedColumnName = "Code_Inject", nullable = false,
                insertable = false, updatable = false),
        @JoinColumn(name = "CodeSoc", referencedColumnName = "CodeSoc", nullable = false,
                insertable = false, updatable = false)
    })
    private ReleveEntete releveEntete;

    public ReleveBanque() {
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

    public ReleveEntete getReleveEntete() {
        return releveEntete;
    }

    public void setReleveEntete(ReleveEntete releveEntete) {
        this.releveEntete = releveEntete;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
    public String getModeP() {
        return modeP;
    }

    public void setModeP(String modeP) {
        this.modeP = modeP;
    }
    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }
    public String getRap() {
        return rap;
    }

    public void setRap(String rap) {
        this.rap = rap;
    }
    public String getNumCpt() {
        return numCpt;
    }

    public void setNumCpt(String numCpt) {
        this.numCpt = numCpt;
    }
    public String getExercice() {
        return exercice;
    }

    public void setExercice(String exercice) {
        this.exercice = exercice;
    }
    public String getCptBan() {
        return cptBan;
    }

    public void setCptBan(String cptBan) {
        this.cptBan = cptBan;
    }
    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
    public String getTypMvt() {
        return typMvt;
    }

    public void setTypMvt(String typMvt) {
        this.typMvt = typMvt;
    }
    public String getLettre() {
        return lettre;
    }

    public void setLettre(String lettre) {
        this.lettre = lettre;
    }
    public String getNatLet() {
        return natLet;
    }

    public void setNatLet(String natLet) {
        this.natLet = natLet;
    }
    public String getTypeLet() {
        return typeLet;
    }

    public void setTypeLet(String typeLet) {
        this.typeLet = typeLet;
    }
    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }
    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }
    public String getCodeInject() {
        return codeInject;
    }

    public void setCodeInject(String codeInject) {
        this.codeInject = codeInject;
    }
    public boolean isIsfraisBanc() {
        return isfraisBanc;
    }

    public void setIsfraisBanc(boolean isfraisBanc) {
        this.isfraisBanc = isfraisBanc;
    }
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }
    public String getNumVir() {
        return numVir;
    }

    public void setNumVir(String numVir) {
        this.numVir = numVir;
    }
    public String getCodeTier() {
        return codeTier;
    }

    public void setCodeTier(String codeTier) {
        this.codeTier = codeTier;
    }
}
