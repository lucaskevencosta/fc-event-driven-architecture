package br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid;

import java.math.BigDecimal;
import java.util.UUID;

public record GetBalanceByAccountIdOutputData(
        UUID accountId,
        BigDecimal amount
) {
}
