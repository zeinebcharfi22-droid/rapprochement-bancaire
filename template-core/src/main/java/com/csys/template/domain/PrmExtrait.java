package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.EmbeddedId;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "prmExtrait", schema = "dbo")
public class PrmExtrait implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private PrmExtraitPK id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "CodeSoc", referencedColumnName = "Code", nullable = false,
            insertable = false, updatable = false)
    private Societe societe;

    public PrmExtrait() {
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    public PrmExtraitPK getId() {
        return id;
    }

    public void setId(PrmExtraitPK id) {
        this.id = id;
    }

    public String getIndexColonne() {
        return id == null ? null : id.getIndexColonne();
    }

    public void setIndexColonne(String indexColonne) {
        if (id == null) id = new PrmExtraitPK();
        id.setIndexColonne(indexColonne);
    }

    public String getIndexColonneExtrait() {
        return id == null ? null : id.getIndexColonneExtrait();
    }

    public void setIndexColonneExtrait(String indexColonneExtrait) {
        if (id == null) id = new PrmExtraitPK();
        id.setIndexColonneExtrait(indexColonneExtrait);
    }

    public String getBanque() {
        return id == null ? null : id.getBanque();
    }

    public void setBanque(String banque) {
        if (id == null) id = new PrmExtraitPK();
        id.setBanque(banque);
    }

    public String getCodeSoc() {
        return id == null ? null : id.getCodeSoc();
    }

    public void setCodeSoc(String codeSoc) {
        if (id == null) id = new PrmExtraitPK();
        id.setCodeSoc(codeSoc);
    }
}
