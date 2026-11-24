package com.csys.template.factory;

import com.csys.template.domain.ReleveEntete;
import com.csys.template.dto.ReleveEnteteDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ReleveEnteteFactory {

    public static ReleveEnteteDTO releveEnteteToReleveEnteteDTO(ReleveEntete releveEntete) {
        if (releveEntete == null) return null;
        ReleveEnteteDTO dto = new ReleveEnteteDTO();
        BeanUtils.copyProperties(releveEntete, dto);
        return dto;
    }

    public static ReleveEntete releveEnteteDTOToReleveEntete(ReleveEnteteDTO dto) {
        if (dto == null) return null;
        ReleveEntete entity = new ReleveEntete();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<ReleveEnteteDTO> releveEnteteToReleveEnteteDTOs(Collection<ReleveEntete> entities) {
        List<ReleveEnteteDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(releveEnteteToReleveEnteteDTO(entity)));
        return dtos;
    }
}