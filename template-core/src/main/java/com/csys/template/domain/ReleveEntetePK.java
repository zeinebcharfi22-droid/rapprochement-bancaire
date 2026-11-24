package com.csys.template.domain;

import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class ReleveEntetePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Column(name = "Code_Inject", nullable = false, length = 10)
    private String codeInject;

    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    public ReleveEntetePK() {
    }

    public ReleveEntetePK(String codeInject, String codeSoc) {
        this.codeInject = codeInject;
        this.codeSoc = codeSoc;
    }

    public String getCodeInject() {
        return codeInject;
    }

    public void setCodeInject(String codeInject) {
        this.codeInject = codeInject;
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
        if (!(object instanceof ReleveEntetePK)) return false;
        ReleveEntetePK other = (ReleveEntetePK) object;
        return Objects.equals(codeInject, other.codeInject) && Objects.equals(codeSoc, other.codeSoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeInject, codeSoc);
    }
}
