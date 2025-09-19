package br.lucaskeven.fullcycle.eda.balancecore.infrastructure.event;

import br.lucaskeven.fullcycle.eda.balancecore.infrastructure.jpa.entity.AccountJpaEntity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BalancesEventListener implements EventListenerInterface {
    private static final Logger log = LoggerFactory.getLogger(BalancesEventListener.class);
    ObjectMapper objectMapper;
    BalancesEventGateway balancesEventGateway;

    public BalancesEventListener(BalancesEventGateway balancesEventGateway) {
        this.objectMapper = new ObjectMapper();
        this.balancesEventGateway = balancesEventGateway;
    }

    @Override
    @KafkaListener(topics = "balances", groupId = "balance-core-server")
    public void consume(String message) throws JsonProcessingException {
        log.info("Listening 'balances' from kafka");
        log.info("Message: {}", message);

        log.info("Serializing...");
        BalanceUpdatedEventWrapper input = objectMapper.readValue(message, BalanceUpdatedEventWrapper.class);

        log.info("Saving in DB...");
        AccountJpaEntity accountFrom = new AccountJpaEntity();
        accountFrom.setAccountId(input.payload().accountIdFrom());
        accountFrom.setAmount(input.payload().balanceAccountIdFrom());
        balancesEventGateway.saveAccountJpaEntity(accountFrom);

        AccountJpaEntity accountTo = new AccountJpaEntity();
        accountTo.setAccountId(input.payload().accountIdTo());
        accountTo.setAmount(input.payload().balanceAccountIdTo());
        balancesEventGateway.saveAccountJpaEntity(accountTo);

        log.info("Completed");
    }
}
