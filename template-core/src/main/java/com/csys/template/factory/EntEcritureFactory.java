package com.csys.template.factory;

import com.csys.template.domain.EntEcriture;
import com.csys.template.dto.EntEcritureDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class EntEcritureFactory {

    public static EntEcritureDTO entEcritureToEntEcritureDTO(EntEcriture entEcriture) {
        if (entEcriture == null) return null;
        EntEcritureDTO dto = new EntEcritureDTO();
        BeanUtils.copyProperties(entEcriture, dto);
        return dto;
    }

    public static EntEcriture entEcritureDTOToEntEcriture(EntEcritureDTO dto) {
        if (dto == null) return null;
        EntEcriture entity = new EntEcriture();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<EntEcritureDTO> entEcritureToEntEcritureDTOs(Collection<EntEcriture> entities) {
        List<EntEcritureDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(entEcritureToEntEcritureDTO(entity)));
        return dtos;
    }
}