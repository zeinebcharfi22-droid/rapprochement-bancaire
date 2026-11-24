package com.csys.template.factory;

import com.csys.template.domain.Rapprochement;
import com.csys.template.dto.RapprochementDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class RapprochementFactory {

    public static RapprochementDTO rapprochementToRapprochementDTO(Rapprochement rapprochement) {
        if (rapprochement == null) return null;
        RapprochementDTO dto = new RapprochementDTO();
        BeanUtils.copyProperties(rapprochement, dto);
        return dto;
    }

    public static Rapprochement rapprochementDTOToRapprochement(RapprochementDTO dto) {
        if (dto == null) return null;
        Rapprochement entity = new Rapprochement();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<RapprochementDTO> rapprochementToRapprochementDTOs(Collection<Rapprochement> entities) {
        List<RapprochementDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(rapprochementToRapprochementDTO(entity)));
        return dtos;
    }
}