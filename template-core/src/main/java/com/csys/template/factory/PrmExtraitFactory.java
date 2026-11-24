package com.csys.template.factory;

import com.csys.template.domain.PrmExtrait;
import com.csys.template.dto.PrmExtraitDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PrmExtraitFactory {

    public static PrmExtraitDTO prmExtraitToPrmExtraitDTO(PrmExtrait prmExtrait) {
        if (prmExtrait == null) return null;
        PrmExtraitDTO dto = new PrmExtraitDTO();
        BeanUtils.copyProperties(prmExtrait, dto);
        return dto;
    }

    public static PrmExtrait prmExtraitDTOToPrmExtrait(PrmExtraitDTO dto) {
        if (dto == null) return null;
        PrmExtrait entity = new PrmExtrait();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<PrmExtraitDTO> prmExtraitToPrmExtraitDTOs(Collection<PrmExtrait> entities) {
        List<PrmExtraitDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(prmExtraitToPrmExtraitDTO(entity)));
        return dtos;
    }
}