package br.lucaskeven.fullcycle.eda.balancecore.application.gateway;

import br.lucaskeven.fullcycle.eda.balancecore.domain.Account;

import java.util.Optional;
import java.util.UUID;

public interface BalanceGateway {
    Optional<Account> getBalanceByAccountId(UUID accountId);
}
