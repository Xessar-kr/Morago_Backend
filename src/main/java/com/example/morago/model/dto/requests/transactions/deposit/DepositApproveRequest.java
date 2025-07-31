package com.example.morago.model.dto.requests.transactions.deposit;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record DepositApproveRequest(
    @Schema(description = "Sum", example = "20000")
    BigDecimal sum
) {}
