package com.csys.template.domain;

import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class CompteBancairePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Column(name = "numCompteB", nullable = false, length = 50)
    private String numCompteB;

    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    public CompteBancairePK() {
    }

    public CompteBancairePK(String numCompteB, String codeSoc) {
        this.numCompteB = numCompteB;
        this.codeSoc = codeSoc;
    }

    public String getNumCompteB() {
        return numCompteB;
    }

    public void setNumCompteB(String numCompteB) {
        this.numCompteB = numCompteB;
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
        if (!(object instanceof CompteBancairePK)) return false;
        CompteBancairePK other = (CompteBancairePK) object;
        return Objects.equals(numCompteB, other.numCompteB) && Objects.equals(codeSoc, other.codeSoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numCompteB, codeSoc);
    }
}
