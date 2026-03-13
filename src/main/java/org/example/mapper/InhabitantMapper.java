package org.example.mapper;

import org.example.domain.Inhabitant;
import org.example.web.dto.GeneralInfoDto;
import org.example.web.dto.InhabitantDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface InhabitantMapper {
    InhabitantMapper INSTANCE = Mappers.getMapper(InhabitantMapper.class);
    @Mapping(target="generalInfo", source="generalInfo")
    InhabitantDto toResponseDto(Inhabitant inh);
}
