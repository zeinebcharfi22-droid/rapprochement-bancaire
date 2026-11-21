package com.csys.template.factory;

import com.csys.template.domain.Societe;
import com.csys.template.dto.SocieteDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Convertit les sociétés entre les entités JPA et les DTO exposés par l'API.
 */
public class SocieteFactory {

    /**
     * Copie les données d'une entité société dans un DTO.
     *
     * @param societe entité source, éventuellement nulle
     * @return DTO correspondant, ou {@code null} si la source est nulle
     */
    public static SocieteDTO societeToSocieteDTO(Societe societe) {
        if (societe == null) {
            return null;
        }
        SocieteDTO dto = new SocieteDTO();
        dto.setCode(societe.getCode());
        dto.setNom(societe.getNom());
        dto.setTel(societe.getTel());
        dto.setFax(societe.getFax());
        dto.setAdresse(societe.getAdresse());
        dto.setMatFisc(societe.getMatFisc());
        dto.setMatCNSS(societe.getMatCNSS());
        return dto;
    }

    /**
     * Copie les données d'un DTO dans une nouvelle entité société.
     *
     * @param dto données transférées depuis l'API, éventuellement nulles
     * @return entité correspondante, ou {@code null} si le DTO est nul
     */
    public static Societe societeDTOToSociete(SocieteDTO dto) {
        if (dto == null) {
            return null;
        }
        Societe societe = new Societe();
        societe.setCode(dto.getCode());
        societe.setNom(dto.getNom());
        societe.setTel(dto.getTel());
        societe.setFax(dto.getFax());
        societe.setAdresse(dto.getAdresse());
        societe.setMatFisc(dto.getMatFisc());
        societe.setMatCNSS(dto.getMatCNSS());
        return societe;
    }

    /**
     * Convertit une collection d'entités société en collection de DTO.
     *
     * @param societes entités à convertir
     * @return liste de DTO, vide si la collection source est nulle
     */
    public static Collection<SocieteDTO> societeToSocieteDTOs(Collection<Societe> societes) {
        List<SocieteDTO> dtos = new ArrayList<>();
        if (societes != null) {
            societes.forEach(s -> dtos.add(societeToSocieteDTO(s)));
        }
        return dtos;
    }
}
