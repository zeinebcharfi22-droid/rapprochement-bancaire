package com.csys.template.domain;

import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class RapprochementPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Column(name = "CodeRap", nullable = false, length = 4)
    private String codeRap;

    @NotNull
    @Column(name = "NumCPt", nullable = false, length = 10)
    private String numCpt;

    @NotNull
    @Column(name = "Exercice", nullable = false, length = 4)
    private String exercice;

    public RapprochementPK() {
    }

    public RapprochementPK(String codeRap, String numCpt, String exercice) {
        this.codeRap = codeRap;
        this.numCpt = numCpt;
        this.exercice = exercice;
    }

    public String getCodeRap() {
        return codeRap;
    }

    public void setCodeRap(String codeRap) {
        this.codeRap = codeRap;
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

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof RapprochementPK)) return false;
        RapprochementPK other = (RapprochementPK) object;
        return Objects.equals(codeRap, other.codeRap) && Objects.equals(numCpt, other.numCpt) && Objects.equals(exercice, other.exercice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codeRap, numCpt, exercice);
    }
}
