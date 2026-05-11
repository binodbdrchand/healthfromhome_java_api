package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.MedicalRecordDto;
import com.healthfromhome.api.entity.MedicalRecord;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PrescriptionMapper.class})
public interface MedicalRecordMapper {

    MedicalRecordDto toDto(MedicalRecord medicalRecord);

    @Mapping(target = "id", ignore = true)
    MedicalRecord toEntity(MedicalRecordDto dto);

}