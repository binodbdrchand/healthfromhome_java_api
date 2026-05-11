package com.healthfromhome.api.mapper;

import com.healthfromhome.api.dto.PromotionDto;
import com.healthfromhome.api.entity.Promotion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PromotionMapper {

    PromotionDto toDto(Promotion promotion);

    Promotion toEntity(PromotionDto dto);

}