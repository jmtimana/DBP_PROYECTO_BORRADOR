package com.skillmatch.dto.mapper;

import com.skillmatch.dto.response.PostulacionResponse;
import com.skillmatch.model.entity.Postulacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostulacionMapper {
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userNombre", expression = "java(postulacion.getUser().getNombre() + ' ' + postulacion.getUser().getApellido())")
    @Mapping(target = "ofertaLaboralId", source = "ofertaLaboral.id")
    @Mapping(target = "ofertaTitulo", source = "ofertaLaboral.titulo")
    PostulacionResponse toResponse(Postulacion postulacion);
}
