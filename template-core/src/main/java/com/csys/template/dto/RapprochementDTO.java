package com.csys.template.dto;

import java.util.Date;
import java.math.BigDecimal;

public class RapprochementDTO {

    private String codeRap;
    private Date dateC;
    private String pieceC;
    private String libelleC;
    private Date dateB;
    private String pieceB;
    private String modeB;
    private BigDecimal montant;
    private String codJou;
    private String numCpt;
    private String exercice;
    private Long num;
    private String modePc;
    private String referenceC;
    private BigDecimal mntC;
    private String modePb;
    private String referenceB;
    private BigDecimal mntB;
    private String cptBan;
    private Long userId;

    public String getCodeRap() {
        return codeRap;
    }

    public void setCodeRap(String codeRap) {
        this.codeRap = codeRap;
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
