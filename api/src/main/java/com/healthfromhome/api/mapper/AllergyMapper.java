package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.AllergyDto;
import com.healthfromhome.api.entity.Allergy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AllergyMapper {

    AllergyDto toDto(Allergy allergy);

    @Mapping(target = "id", ignore = true)
    Allergy toEntity(AllergyDto dto);

}