package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.EmbeddedId;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.math.BigDecimal;

@Entity
@Table(name = "Rapprochement", schema = "dbo")
public class Rapprochement implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private RapprochementPK id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DateC")
    private Date dateC;

    @Column(name = "PieceC", length = 50)
    private String pieceC;

    @Column(name = "LibelleC", length = 50)
    private String libelleC;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DateB")
    private Date dateB;

    @Column(name = "PieceB", length = 50)
    private String pieceB;

    @Column(name = "ModeB", length = 50)
    private String modeB;

    @Column(name = "Montant", precision = 18, scale = 0)
    private BigDecimal montant;

    @Column(name = "CodJou", length = 4)
    private String codJou;

    @Column(name = "Num", insertable = false, updatable = false)
    private Long num;

    @NotNull
    @Column(name = "Mode_PC", nullable = false, length = 2)
    private String modePc;

    @NotNull
    @Column(name = "ReferenceC", nullable = false, length = 20)
    private String referenceC;

    @NotNull
    @Column(name = "MntC", nullable = false, precision = 18, scale = 3)
    private BigDecimal mntC;

    @NotNull
    @Column(name = "Mode_PB", nullable = false, length = 2)
    private String modePb;

    @NotNull
    @Column(name = "ReferenceB", nullable = false, length = 20)
    private String referenceB;

    @NotNull
    @Column(name = "MntB", nullable = false, precision = 18, scale = 3)
    private BigDecimal mntB;

    @NotNull
    @Column(name = "CptBan", nullable = false, length = 20)
    private String cptBan;

    @NotNull
    @Column(name = "UserID", nullable = false, precision = 18, scale = 0)
    private Long userId;

    public Rapprochement() {
    }

    public RapprochementPK getId() {
        return id;
    }

    public void setId(RapprochementPK id) {
        this.id = id;
    }

    public String getCodeRap() {
        return id == null ? null : id.getCodeRap();
    }

    public void setCodeRap(String codeRap) {
        if (id == null) id = new RapprochementPK();
        id.setCodeRap(codeRap);
    }

    public String getNumCpt() {
        return id == null ? null : id.getNumCpt();
    }

    public void setNumCpt(String numCpt) {
        if (id == null) id = new RapprochementPK();
        id.setNumCpt(numCpt);
    }

    public String getExercice() {
        return id == null ? null : id.getExercice();
    }

    public void setExercice(String exercice) {
        if (id == null) id = new RapprochementPK();
        id.setExercice(exercice);
    }

    public Date getDateC() {
        return dateC;
    }

    public void setDateC(Date dateC) {
        this.dateC = dateC;
    }
    public String getPieceC() {
        return pieceC;
    }

    public void setPieceC(String pieceC) {
        this.pieceC = pieceC;
    }
    public String getLibelleC() {
        return libelleC;
    }

    public void setLibelleC(String libelleC) {
        this.libelleC = libelleC;
    }
    public Date getDateB() {
        return dateB;
    }

    public void setDateB(Date dateB) {
        this.dateB = dateB;
    }
    public String getPieceB() {
        return pieceB;
    }

    public void setPieceB(String pieceB) {
        this.pieceB = pieceB;
    }
    public String getModeB() {
        return modeB;
    }

    public void setModeB(String modeB) {
        this.modeB = modeB;
    }
    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }
    public String getCodJou() {
        return codJou;
    }

    public void setCodJou(String codJou) {
        this.codJou = codJou;
    }
    public Long getNum() {
        return num;
    }

    public void setNum(Long num) {
        this.num = num;
    }
    public String getModePc() {
        return modePc;
    }

    public void setModePc(String modePc) {
        this.modePc = modePc;
    }
    public String getReferenceC() {
        return referenceC;
    }

    public void setReferenceC(String referenceC) {
        this.referenceC = referenceC;
    }
    public BigDecimal getMntC() {
        return mntC;
    }

    public void setMntC(BigDecimal mntC) {
        this.mntC = mntC;
    }
    public String getModePb() {
        return modePb;
    }

    public void setModePb(String modePb) {
        this.modePb = modePb;
    }
    public String getReferenceB() {
        return referenceB;
    }

    public void setReferenceB(String referenceB) {
        this.referenceB = referenceB;
    }
    public BigDecimal getMntB() {
        return mntB;
    }

    public void setMntB(BigDecimal mntB) {
        this.mntB = mntB;
    }
    public String getCptBan() {
        return cptBan;
    }

    public void setCptBan(String cptBan) {
        this.cptBan = cptBan;
    }
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
