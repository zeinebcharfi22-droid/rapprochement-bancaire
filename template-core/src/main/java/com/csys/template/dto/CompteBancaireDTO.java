package com.csys.template.dto;

public class CompteBancaireDTO {

    private String numCompteB;
    private String desCompteB;
    private String codeSoc;
    private boolean fraisTVAGrouper;
    private String codJou;

    public String getNumCompteB() {
        return numCompteB;
    }

    public void setNumCompteB(String numCompteB) {
        this.numCompteB = numCompteB;
    }
    public String getDesCompteB() {
        return desCompteB;
    }

    public void setDesCompteB(String desCompteB) {
        this.desCompteB = desCompteB;
    }
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }
    public boolean isFraisTVAGrouper() {
        return fraisTVAGrouper;
    }

    public void setFraisTVAGrouper(boolean fraisTVAGrouper) {
        this.fraisTVAGrouper = fraisTVAGrouper;
    }
    public String getCodJou() {
        return codJou;
    }

    public void setCodJou(String codJou) {
        this.codJou = codJou;
    }
}
