package com.healthfromhome.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BillingDto(
        Long id,
        Long patientId,
        String patientName,
        BigDecimal amount,
        BigDecimal discountAmount,
        String description,
        String status,
        LocalDate dueDate,
        Long promotionId,
        String promotionCode
) {}