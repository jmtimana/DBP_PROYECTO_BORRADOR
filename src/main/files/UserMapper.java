package com.skillmatch.dto.mapper;

import com.skillmatch.dto.response.UserDetailResponse;
import com.skillmatch.dto.response.UserResponse;
import com.skillmatch.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {HabilidadMapper.class})
public interface UserMapper {

    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "apellido", source = "apellido")
    UserResponse toResponse(User user);

    @Mapping(target = "habilidades", source = "habilidades")
    UserDetailResponse toDetailResponse(User user);
}
