package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event;

import com.fasterxml.jackson.core.JsonProcessingException;

public interface EventListenerInterface {
    void consume(String message) throws JsonProcessingException;
}
