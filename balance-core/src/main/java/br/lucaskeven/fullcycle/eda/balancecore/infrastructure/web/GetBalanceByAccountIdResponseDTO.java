package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.web;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;

public record GetBalanceByAccountIdResponseDTO(
        @Schema(description = "ID da conta", example = "bd4c3041-4ff9-4efc-86f0-fffc38841fa3")
        UUID accountId,

        @Schema(description = "Saldo da conta", example = "100.00")
        BigDecimal balance
) {
}
