package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.RoomDto;
import com.healthfromhome.api.entity.Room;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(target = "departmentName", source = "department.name")
    RoomDto toDto(Room room);

    @Mapping(target = "id", ignore = true)
    Room toEntity(RoomDto dto);

}