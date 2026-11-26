package com.csys.template.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Entity
@Table(name = "MotifDiffMntRapproch", schema = "dbo")
public class MotifDiffMntRapproch implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Column(name = "DescriptMotif", nullable = false, length = 150)
    private String descriptMotif;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code", nullable = false, precision = 18, scale = 0)
    private Long code;

    @Column(name = "numCptTrop", length = 10)
    private String numCptTrop;

    @Column(name = "numCptMoins", length = 10)
    private String numCptMoins;

    @Column(name = "CodeSoc", length = 3)
    private String codeSoc;

    @Column(name = "userCreation", length = 30)
    private String userCreation;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "dateCreation")
    private Date dateCreation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CodeSoc", referencedColumnName = "Code",
            insertable = false, updatable = false)
    private Societe societe;

    public MotifDiffMntRapproch() {
    }

    public Societe getSociete() {
        return societe;
    }

    public void setSociete(Societe societe) {
        this.societe = societe;
    }

    public String getDescriptMotif() {
        return descriptMotif;
    }

    public void setDescriptMotif(String descriptMotif) {
        this.descriptMotif = descriptMotif;
    }
    public Long getCode() {
        return code;
    }

    public void setCode(Long code) {
        this.code = code;
    }
    public String getNumCptTrop() {
        return numCptTrop;
    }

    public void setNumCptTrop(String numCptTrop) {
        this.numCptTrop = numCptTrop;
    }
    public String getNumCptMoins() {
        return numCptMoins;
    }

    public void setNumCptMoins(String numCptMoins) {
        this.numCptMoins = numCptMoins;
    }
    public String getCodeSoc() {
        return codeSoc;
    }

    public void setCodeSoc(String codeSoc) {
        this.codeSoc = codeSoc;
    }
    public String getUserCreation() {
        return userCreation;
    }

    public void setUserCreation(String userCreation) {
        this.userCreation = userCreation;
    }
    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
}
