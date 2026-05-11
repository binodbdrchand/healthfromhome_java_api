package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.AppointmentDto;
import com.healthfromhome.api.entity.Appointment;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PatientMapper.class, UserMapper.class})
public interface AppointmentMapper {

    @Mapping(target = "patientName", expression = "java(appointment.getPatient().getFirstName() + \" \" + appointment.getPatient().getLastName())")
    @Mapping(target = "doctorName", expression = "java(appointment.getDoctor() != null ? appointment.getDoctor().getFirstName() + \" \" + appointment.getDoctor().getLastName() : null)")
    @Mapping(target = "departmentName", source = "department.name")
    AppointmentDto toDto(Appointment appointment);

    @Mapping(target = "id", ignore = true)
    Appointment toEntity(AppointmentDto dto);

}