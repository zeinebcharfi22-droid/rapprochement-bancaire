package com.csys.template.dto;

import java.util.Date;
import java.math.BigDecimal;

public class ReleveBanqueDTO {

    private Date date;
    private String modeP;
    private BigDecimal montant;
    private String rap;
    private String numCpt;
    private String exercice;
    private String cptBan;
    private String reference;
    private String typMvt;
    private String lettre;
    private String natLet;
    private String typeLet;
    private String sens;
    private String libelle;
    private String codeSoc;
    private String codeInject;
    private boolean isfraisBanc;
    private String userName;
    private Long code;
    private String numVir;
    private String codeTier;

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
