package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.web;

import br.lucaskeven.fullcycle.eda.balancecore.application.gateway.BalanceGateway;
import br.lucaskeven.fullcycle.eda.balancecore.application.usecase.gatbalancebyaccountid.GetBalanceByAccountIdInteractor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ControllerConfig {
    @Bean
    public GetBalanceByAccountIdInteractor getBalanceByAccountIdInteractor(BalanceGateway gateway) {
        return new GetBalanceByAccountIdInteractor(gateway);
    }
}
