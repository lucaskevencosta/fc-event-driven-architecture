package br.lucaskeven.fullcycle.eda.balancecore.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {
    private UUID id;

    private  UUID accountIdFrom;

    private  UUID accountIdTo;

    private BigDecimal amount;

    private Instant createdAt;
}
