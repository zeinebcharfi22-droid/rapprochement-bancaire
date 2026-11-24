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
public class CptMvtBrPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Temporal(TemporalType.DATE)
    @Column(name = "datMvt", nullable = false)
    private Date datMvt;

    @NotNull
    @Column(name = "codJou", nullable = false, length = 4)
    private String codJou;

    @NotNull
    @Column(name = "codEcr", nullable = false, length = 7)
    private String codEcr;

    @NotNull
    @Column(name = "CodeSoc", nullable = false, length = 3)
    private String codeSoc;

    @NotNull
    @Column(name = "OrdLig", nullable = false, length = 6)
    private String ordLig;

    public CptMvtBrPK() {
    }

    public CptMvtBrPK(Date datMvt, String codJou, String codEcr, String codeSoc, String ordLig) {
        this.datMvt = datMvt;
        this.codJou = codJou;
        this.codEcr = codEcr;
        this.codeSoc = codeSoc;
        this.ordLig = ordLig;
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
    public String getOrdLig() {
        return ordLig;
    }

    public void setOrdLig(String ordLig) {
        this.ordLig = ordLig;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof CptMvtBrPK)) return false;
        CptMvtBrPK other = (CptMvtBrPK) object;
        return Objects.equals(datMvt, other.datMvt) && Objects.equals(codJou, other.codJou) && Objects.equals(codEcr, other.codEcr) && Objects.equals(codeSoc, other.codeSoc) && Objects.equals(ordLig, other.ordLig);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datMvt, codJou, codEcr, codeSoc, ordLig);
    }
}
