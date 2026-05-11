package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.PrescriptionDto;
import com.healthfromhome.api.entity.Prescription;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PrescriptionMapper {

    PrescriptionDto toDto(Prescription prescription);

    @Mapping(target = "id", ignore = true)
    Prescription toEntity(PrescriptionDto dto);

}