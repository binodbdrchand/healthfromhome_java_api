package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.PaymentDto;
import com.healthfromhome.api.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    PaymentDto toDto(Payment payment);

    @Mapping(target = "id", ignore = true)
    Payment toEntity(PaymentDto dto);

}