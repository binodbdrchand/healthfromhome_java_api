package com.healthfromhome.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentDto(
        Long id,
        Long billingId,
        BigDecimal amount,
        LocalDate paymentDate,
        String method,
        String transactionId
) {}