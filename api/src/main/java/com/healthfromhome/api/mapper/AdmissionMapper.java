package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.AdmissionDto;
import com.healthfromhome.api.entity.Admission;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PatientMapper.class, UserMapper.class})
public interface AdmissionMapper {

    @Mapping(target = "patientName", expression = "java(admission.getPatient().getFirstName() + \" \" + admission.getPatient().getLastName())")
    @Mapping(target = "doctorName", expression = "java(admission.getDoctor() != null ? admission.getDoctor().getFirstName() + \" \" + admission.getDoctor().getLastName() : null)")
    @Mapping(target = "roomNumber", source = "room.roomNumber")
    AdmissionDto toDto(Admission admission);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", constant = "false")
    Admission toEntity(AdmissionDto dto);

}