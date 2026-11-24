package com.csys.template.domain;

import java.io.Serializable;
import java.util.Objects;

public class ReleveBanquePK implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long code;

    private String codeSoc;

    public ReleveBanquePK() {
    }

    public ReleveBanquePK(Long code, String codeSoc) {
        this.code = code;
        this.codeSoc = codeSoc;
    }

    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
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
        if (!(object instanceof ReleveBanquePK)) return false;
        ReleveBanquePK other = (ReleveBanquePK) object;
        return Objects.equals(code, other.code) && Objects.equals(codeSoc, other.codeSoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, codeSoc);
    }
}
