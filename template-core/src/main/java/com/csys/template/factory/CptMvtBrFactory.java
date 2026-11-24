package com.csys.template.factory;

import com.csys.template.domain.CptMvtBr;
import com.csys.template.dto.CptMvtBrDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CptMvtBrFactory {

    public static CptMvtBrDTO cptMvtBrToCptMvtBrDTO(CptMvtBr cptMvtBr) {
        if (cptMvtBr == null) return null;
        CptMvtBrDTO dto = new CptMvtBrDTO();
        BeanUtils.copyProperties(cptMvtBr, dto);
        return dto;
    }

    public static CptMvtBr cptMvtBrDTOToCptMvtBr(CptMvtBrDTO dto) {
        if (dto == null) return null;
        CptMvtBr entity = new CptMvtBr();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<CptMvtBrDTO> cptMvtBrToCptMvtBrDTOs(Collection<CptMvtBr> entities) {
        List<CptMvtBrDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(cptMvtBrToCptMvtBrDTO(entity)));
        return dtos;
    }
}