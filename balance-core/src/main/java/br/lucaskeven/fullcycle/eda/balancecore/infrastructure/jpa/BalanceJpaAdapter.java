package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa;

import br.lucaskeven.fullcycle.eda.balancecore.application.gateway.BalanceGateway;
import br.lucaskeven.fullcycle.eda.balancecore.domain.Account;
import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event.BalancesEventGateway;
import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.entity.AccountJpaEntity;
import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.repository.AccountJpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class BalanceJpaAdapter implements BalanceGateway, BalancesEventGateway {

    AccountJpaRepository accountJpaRepository;

    public BalanceJpaAdapter(AccountJpaRepository accountJpaRepository) {
        this.accountJpaRepository = accountJpaRepository;
    }

    @Override
    public Optional<Account> getBalanceByAccountId(UUID accountId) {
        Optional<AccountJpaEntity> jpaEntity = accountJpaRepository.findById(accountId);
        if (jpaEntity.isEmpty()) {
            return Optional.empty();
        }
        Account account = new Account(
                jpaEntity.get().getAccountId(),
                jpaEntity.get().getAmount(),
                jpaEntity.get().getCreatedAt(),
                jpaEntity.get().getUpdatedAt()
        );
        return Optional.of(account);
    }

    @Override
    public AccountJpaEntity saveAccountJpaEntity(AccountJpaEntity jpaEntity) {
        return accountJpaRepository.saveAndFlush(jpaEntity);
    }
}
