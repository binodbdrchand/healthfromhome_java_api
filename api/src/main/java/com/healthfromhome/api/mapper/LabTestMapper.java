package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.LabTestDto;
import com.healthfromhome.api.entity.LabTest;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PatientMapper.class})
public interface LabTestMapper {

    @Mapping(target = "patientName", expression = "java(labTest.getPatient().getFirstName() + \" \" + labTest.getPatient().getLastName())")
    LabTestDto toDto(LabTest labTest);

    @Mapping(target = "id", ignore = true)
    LabTest toEntity(LabTestDto dto);

}