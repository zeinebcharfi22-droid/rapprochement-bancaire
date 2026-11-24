package com.csys.template.dto;

import java.util.Date;

public class MotifDiffMntRapprochDTO {

    private String descriptMotif;
    private Long code;
    private String numCptTrop;
    private String numCptMoins;
    private String codeSoc;
    private String userCreation;
    private Date dateCreation;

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
