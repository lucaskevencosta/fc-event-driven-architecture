package br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid;

import java.util.UUID;

public record GetBalanceByAccountIdInput(
        UUID accountId
) {
}
