package com.csys.template.dto;

public class PrmExtraitDTO {

    private String indexColonne;
    private String indexColonneExtrait;
    private String banque;
    private String codeSoc;

    public String getIndexColonne() {
        return indexColonne;
    }

    public void setIndexColonne(String indexColonne) {
        this.indexColonne = indexColonne;
    }
    public String getIndexColonneExtrait() {
        return indexColonneExtrait;
    }

    public void setIndexColonneExtrait(String indexColonneExtrait) {
        this.indexColonneExtrait = indexColonneExtrait;
    }
    public String getBanque() {
        return banque;
    }

    public void setBanque(String banque) {
        this.banque = banque;
    }
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }
}
