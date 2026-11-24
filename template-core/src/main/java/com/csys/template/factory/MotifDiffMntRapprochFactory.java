package com.csys.template.factory;

import com.csys.template.domain.MotifDiffMntRapproch;
import com.csys.template.dto.MotifDiffMntRapprochDTO;
import org.springframework.beans.BeanUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class MotifDiffMntRapprochFactory {

    public static MotifDiffMntRapprochDTO motifDiffMntRapprochToMotifDiffMntRapprochDTO(MotifDiffMntRapproch motifDiffMntRapproch) {
        if (motifDiffMntRapproch == null) return null;
        MotifDiffMntRapprochDTO dto = new MotifDiffMntRapprochDTO();
        BeanUtils.copyProperties(motifDiffMntRapproch, dto);
        return dto;
    }

    public static MotifDiffMntRapproch motifDiffMntRapprochDTOToMotifDiffMntRapproch(MotifDiffMntRapprochDTO dto) {
        if (dto == null) return null;
        MotifDiffMntRapproch entity = new MotifDiffMntRapproch();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    public static Collection<MotifDiffMntRapprochDTO> motifDiffMntRapprochToMotifDiffMntRapprochDTOs(Collection<MotifDiffMntRapproch> entities) {
        List<MotifDiffMntRapprochDTO> dtos = new ArrayList<>();
        if (entities != null) entities.forEach(entity -> dtos.add(motifDiffMntRapprochToMotifDiffMntRapprochDTO(entity)));
        return dtos;
    }
}