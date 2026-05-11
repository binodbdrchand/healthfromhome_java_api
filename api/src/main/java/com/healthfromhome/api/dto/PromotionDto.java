package com.healthfromhome.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PromotionDto(
        Long id,
        String code,
        String name,
        String description,
        String discountType,
        BigDecimal discountValue,
        BigDecimal maxDiscountAmount,
        BigDecimal minimumAmountRequired,
        LocalDateTime validFrom,
        LocalDateTime validUntil,
        Integer usageLimit,
        Integer usedCount,
        boolean isActive
) {}