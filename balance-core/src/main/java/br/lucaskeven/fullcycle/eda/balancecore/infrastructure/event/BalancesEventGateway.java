package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event;

import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.entity.AccountJpaEntity;

public interface BalancesEventGateway {
    AccountJpaEntity saveAccountJpaEntity(AccountJpaEntity jpaEntity);
}
