package br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid;

import br.lucaskeven.fullcycle.eda.balancecore.application.gateway.BalanceGateway;
import br.lucaskeven.fullcycle.eda.balancecore.domain.Account;

import java.util.Optional;

public class GetBalanceByAccountIdInteractor implements GetBalanceByAccountIdUsecase{

    BalanceGateway gateway;

    public GetBalanceByAccountIdInteractor(BalanceGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void execute(GetBalanceByAccountIdInput input, GatBalanceByAccountIdOutput output) {
        Optional<Account> account = gateway.getBalanceByAccountId(input.accountId());
        account.ifPresent(value -> output.present(
                new GetBalanceByAccountIdOutputData(
                        value.getAccountId(),
                        value.getAmount()
                )
        ));
    }
}
