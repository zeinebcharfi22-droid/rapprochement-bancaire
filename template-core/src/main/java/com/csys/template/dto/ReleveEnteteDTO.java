package com.csys.template.dto;

import java.util.Date;
import java.math.BigDecimal;

public class ReleveEnteteDTO {

    private String codeInject;
    private Date dateInject;
    private String numCpt;
    private Date moisInject;
    private BigDecimal solde;
    private String userInject;
    private boolean sd;
    private String codeSoc;
    private Date dateDu;
    private Date dateAu;
    private String codeTier;

    public String getCodeInject() {
        return codeInject;
    }

    public void setCodeInject(String codeInject) {
        this.codeInject = codeInject;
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
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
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
