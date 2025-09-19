package br.lucaskeven.fullcycle.eda.balancecore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.kafka.annotation.EnableKafka;

@EnableJpaAuditing
@SpringBootApplication
@EnableKafka
public class BalanceCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BalanceCoreApplication.class, args);
	}

}
