package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.BillingDto;
import com.healthfromhome.api.entity.Billing;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {PatientMapper.class})
public interface BillingMapper {

    @Mapping(target = "patientName", expression = "java(billing.getPatient().getFirstName() + \" \" + billing.getPatient().getLastName())")
    @Mapping(target = "promotionCode", source = "appliedPromotion.code")
    BillingDto toDto(Billing billing);

    @Mapping(target = "id", ignore = true)
    Billing toEntity(BillingDto dto);

}