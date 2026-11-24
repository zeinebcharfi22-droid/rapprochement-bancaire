package com.csys.template.domain;

import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

@Embeddable
public class EntEcriturePK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DatMvt", nullable = false)
    private Date datMvt;

    @NotNull
    @Column(name = "CodJou", nullable = false, length = 4)
    private String codJou;

    @NotNull
    @Column(name = "CodEcr", nullable = false, length = 20)
    private String codEcr;

    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    public EntEcriturePK() {
    }

    public EntEcriturePK(Date datMvt, String codJou, String codEcr, String codeSoc) {
        this.datMvt = datMvt;
        this.codJou = codJou;
        this.codEcr = codEcr;
        this.codeSoc = codeSoc;
    }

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

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof EntEcriturePK)) return false;
        EntEcriturePK other = (EntEcriturePK) object;
        return Objects.equals(datMvt, other.datMvt) && Objects.equals(codJou, other.codJou) && Objects.equals(codEcr, other.codEcr) && Objects.equals(codeSoc, other.codeSoc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datMvt, codJou, codEcr, codeSoc);
    }
}
