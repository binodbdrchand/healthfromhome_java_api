package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.UserSummaryDto;
import com.healthfromhome.api.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "departmentName", source = "department.name")
    UserSummaryDto toSummaryDto(User user);

}