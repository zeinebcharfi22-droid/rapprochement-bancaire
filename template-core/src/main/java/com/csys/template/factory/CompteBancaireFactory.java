package com.csys.template.factory;

import com.csys.template.domain.CompteBancaire;
import com.csys.template.dto.CompteBancaireDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CompteBancaireFactory {

    public static CompteBancaireDTO compteBancaireToCompteBancaireDTO(CompteBancaire compteBancaire) {
        if (compteBancaire == null) return null;
        CompteBancaireDTO dto = new CompteBancaireDTO();
        BeanUtils.copyProperties(compteBancaire, dto);
        return dto;
    }

    public static CompteBancaire compteBancaireDTOToCompteBancaire(CompteBancaireDTO dto) {
        if (dto == null) return null;
        CompteBancaire entity = new CompteBancaire();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<CompteBancaireDTO> compteBancaireToCompteBancaireDTOs(Collection<CompteBancaire> entities) {
        List<CompteBancaireDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(compteBancaireToCompteBancaireDTO(entity)));
        return dtos;
    }
}