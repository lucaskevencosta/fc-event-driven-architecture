package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BalanceUpdatedEventWrapper(
        @JsonProperty("Name")
        String name,

        @JsonProperty("Payload")
        BalanceUpdatedEventInput payload
) {
}
