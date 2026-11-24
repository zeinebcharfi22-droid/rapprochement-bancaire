package com.csys.template.dto;

import java.util.Date;
import java.math.BigDecimal;

public class CptMvtBrDTO {

    private Date datMvt;
    private String codJou;
    private String codEcr;
    private String codeSoc;
    private String ordLig;
    private String numCpt;
    private String codetier;
    private String libMvt;
    private BigDecimal debCpt;
    private BigDecimal creCpt;
    private String refImp;
    private Date echeance;
    private String identifiant;
    private Integer exercice;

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
    public String getOrdLig() {
        return ordLig;
    }

    public void setOrdLig(String ordLig) {
        this.ordLig = ordLig;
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
