package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.EmbeddedId;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "CptMvtBr", schema = "dbo")
public class CptMvtBr implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private CptMvtBrPK id;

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

    @NotNull
    @Column(name = "NumCpt", nullable = false, length = 10)
    private String numCpt;

    @Column(name = "codetier", length = 10)
    private String codetier;

    @NotNull
    @Column(name = "libMvt", nullable = false, length = 200)
    private String libMvt;

    @NotNull
    @Column(name = "debCpt", nullable = false, precision = 18, scale = 3)
    private BigDecimal debCpt;

    @NotNull
    @Column(name = "creCpt", nullable = false, precision = 18, scale = 3)
    private BigDecimal creCpt;

    @NotNull
    @Column(name = "refImp", nullable = false, length = 30)
    private String refImp;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "echeance")
    private Date echeance;

    @Column(name = "Identifiant", length = 20)
    private String identifiant;

    @Column(name = "exercice", insertable = false, updatable = false)
    private Integer exercice;

    public CptMvtBr() {
    }

    public CptMvtBrPK getId() {
        return id;
    }

    public void setId(CptMvtBrPK id) {
        this.id = id;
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

    public Date getDatMvt() {
        return id == null ? null : id.getDatMvt();
    }

    public void setDatMvt(Date datMvt) {
        if (id == null) id = new CptMvtBrPK();
        id.setDatMvt(datMvt);
    }

    public String getCodJou() {
        return id == null ? null : id.getCodJou();
    }

    public void setCodJou(String codJou) {
        if (id == null) id = new CptMvtBrPK();
        id.setCodJou(codJou);
    }

    public String getCodEcr() {
        return id == null ? null : id.getCodEcr();
    }

    public void setCodEcr(String codEcr) {
        if (id == null) id = new CptMvtBrPK();
        id.setCodEcr(codEcr);
    }

    public String getCodeSoc() {
        return id == null ? null : id.getCodeSoc();
    }

    public void setCodeSoc(String codeSoc) {
        if (id == null) id = new CptMvtBrPK();
        id.setCodeSoc(codeSoc);
    }

    public String getOrdLig() {
        return id == null ? null : id.getOrdLig();
    }

    public void setOrdLig(String ordLig) {
        if (id == null) id = new CptMvtBrPK();
        id.setOrdLig(ordLig);
    }

    public String getNumCpt() {
        return numCpt;
    }

    public void setNumCpt(String numCpt) {
        this.numCpt = numCpt;
    }
    public String getCodetier() {
        return codetier;
    }

    public void setCodetier(String codetier) {
        this.codetier = codetier;
    }
    public String getLibMvt() {
        return libMvt;
    }

    public void setLibMvt(String libMvt) {
        this.libMvt = libMvt;
    }
    public BigDecimal getDebCpt() {
        return debCpt;
    }

    public void setDebCpt(BigDecimal debCpt) {
        this.debCpt = debCpt;
    }
    public BigDecimal getCreCpt() {
        return creCpt;
    }

    public void setCreCpt(BigDecimal creCpt) {
        this.creCpt = creCpt;
    }
    public String getRefImp() {
        return refImp;
    }

    public void setRefImp(String refImp) {
        this.refImp = refImp;
    }
    public Date getEcheance() {
        return echeance;
    }

    public void setEcheance(Date echeance) {
        this.echeance = echeance;
    }
    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }
    public Integer getExercice() {
        return exercice;
    }

    public void setExercice(Integer exercice) {
        this.exercice = exercice;
    }
}
