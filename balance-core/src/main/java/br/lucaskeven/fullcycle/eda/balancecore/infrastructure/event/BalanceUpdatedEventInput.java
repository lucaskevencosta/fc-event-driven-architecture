package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BalanceUpdatedEventInput(
        @JsonProperty("account_id_from")
        UUID accountIdFrom,

        @JsonProperty("account_id_to")
        UUID accountIdTo,

        @JsonProperty("balance_account_id_from")
        BigDecimal balanceAccountIdFrom,

        @JsonProperty("balance_account_id_to")
        BigDecimal balanceAccountIdTo
) {
}
