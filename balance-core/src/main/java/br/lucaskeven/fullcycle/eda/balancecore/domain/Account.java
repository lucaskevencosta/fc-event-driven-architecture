package br.lucaskeven.fullcycle.eda.balancecore.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Account {
    private UUID accountId;

    private BigDecimal amount;

    private Instant createdAt;

    private Instant updatedAt;

    public Account(UUID accountId, BigDecimal amount, Instant createdAt, Instant updatedAt) {
        this.accountId = accountId;
        this.amount = amount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
