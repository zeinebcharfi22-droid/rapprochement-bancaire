package com.csys.template.factory;

import com.csys.template.domain.ReleveBanque;
import com.csys.template.dto.ReleveBanqueDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ReleveBanqueFactory {

    public static ReleveBanqueDTO releveBanqueToReleveBanqueDTO(ReleveBanque releveBanque) {
        if (releveBanque == null) return null;
        ReleveBanqueDTO dto = new ReleveBanqueDTO();
        BeanUtils.copyProperties(releveBanque, dto);
        return dto;
    }

    public static ReleveBanque releveBanqueDTOToReleveBanque(ReleveBanqueDTO dto) {
        if (dto == null) return null;
        ReleveBanque entity = new ReleveBanque();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<ReleveBanqueDTO> releveBanqueToReleveBanqueDTOs(Collection<ReleveBanque> entities) {
        List<ReleveBanqueDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(releveBanqueToReleveBanqueDTO(entity)));
        return dtos;
    }
}