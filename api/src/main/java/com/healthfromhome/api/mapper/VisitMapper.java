package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.VisitDto;
import com.healthfromhome.api.entity.Visit;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PatientMapper.class, UserMapper.class})
public interface VisitMapper {

    @Mapping(target = "patientName", expression = "java(visit.getPatient().getFirstName() + \" \" + visit.getPatient().getLastName())")
    @Mapping(target = "doctorName", expression = "java(visit.getDoctor() != null ? visit.getDoctor().getFirstName() + \" \" + visit.getDoctor().getLastName() : null)")
    VisitDto toDto(Visit visit);

    @Mapping(target = "id", ignore = true)
    Visit toEntity(VisitDto dto);

}