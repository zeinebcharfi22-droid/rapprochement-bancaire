package com.csys.template.domain;

import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class PrmExtraitPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Column(name = "indexColonne", nullable = false, length = 50)
    private String indexColonne;

    @NotNull
    @Column(name = "indexColonneExtrait", nullable = false, length = 50)
    private String indexColonneExtrait;

    @NotNull
    @Column(name = "Banque", nullable = false, length = 10)
    private String banque;

    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    public PrmExtraitPK() {
    }

    public PrmExtraitPK(String indexColonne, String indexColonneExtrait, String banque, String codeSoc) {
        this.indexColonne = indexColonne;
        this.indexColonneExtrait = indexColonneExtrait;
        this.banque = banque;
        this.codeSoc = codeSoc;
    }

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

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof PrmExtraitPK)) return false;
        PrmExtraitPK other = (PrmExtraitPK) object;
        return Objects.equals(indexColonne, other.indexColonne) && Objects.equals(indexColonneExtrait, other.indexColonneExtrait) && Objects.equals(banque, other.banque) && Objects.equals(codeSoc, other.codeSoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(indexColonne, indexColonneExtrait, banque, codeSoc);
    }
}
