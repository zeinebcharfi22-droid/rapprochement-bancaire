package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.EmbeddedId;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "compteBancaire", schema = "dbo")
public class CompteBancaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private CompteBancairePK id;

    @Column(name = "desCompteB", length = 200)
    private String desCompteB;

    @Column(name = "fraisTVAGrouper", nullable = false)
    private boolean fraisTVAGrouper;

    @Column(name = "CodJou", length = 4)
    private String codJou;

    public CompteBancaire() {
    }

    public CompteBancairePK getId() {
        return id;
    }

    public void setId(CompteBancairePK id) {
        this.id = id;
    }

    public String getNumCompteB() {
        return id == null ? null : id.getNumCompteB();
    }

    public void setNumCompteB(String numCompteB) {
        if (id == null) id = new CompteBancairePK();
        id.setNumCompteB(numCompteB);
    }

    public String getCodeSoc() {
        return id == null ? null : id.getCodeSoc();
    }

    public void setCodeSoc(String codeSoc) {
        if (id == null) id = new CompteBancairePK();
        id.setCodeSoc(codeSoc);
    }

    public String getDesCompteB() {
        return desCompteB;
    }

    public void setDesCompteB(String desCompteB) {
        this.desCompteB = desCompteB;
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
