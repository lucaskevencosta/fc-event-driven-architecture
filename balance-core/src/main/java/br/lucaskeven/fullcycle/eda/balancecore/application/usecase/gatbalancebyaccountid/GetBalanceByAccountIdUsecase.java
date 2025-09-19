package br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid;

public interface GetBalanceByAccountIdUsecase {
    void execute(GetBalanceByAccountIdInput input, GatBalanceByAccountIdOutput output);
}
