package com.skillmatch.dto.mapper;

import com.skillmatch.dto.response.OfertaLaboralDetailResponse;
import com.skillmatch.dto.response.OfertaLaboralResponse;
import com.skillmatch.model.entity.OfertaLaboral;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {EmpresaMapper.class, HabilidadMapper.class})
public interface OfertaLaboralMapper {

    @Mapping(target = "empresaId", source = "empresa.id")
    @Mapping(target = "empresaNombre", source = "empresa.razonSocial")
    @Mapping(target = "habilidadesRequeridas", source = "habilidadesRequeridas")
    OfertaLaboralResponse toResponse(OfertaLaboral ofertaLaboral);

    @Mapping(target = "empresa", source = "empresa")
    @Mapping(target = "habilidadesRequeridas", source = "habilidadesRequeridas")
    @Mapping(target = "totalPostulaciones", expression = "java(ofertaLaboral.getPostulaciones().size())")
    OfertaLaboralDetailResponse toDetailResponse(OfertaLaboral ofertaLaboral);
}
