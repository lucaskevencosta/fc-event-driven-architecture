package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.repository;

import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.entity.AccountJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountJpaRepository extends JpaRepository<AccountJpaEntity, UUID> {
}
