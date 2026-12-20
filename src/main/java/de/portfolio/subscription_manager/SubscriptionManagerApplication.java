package de.portfolio.subscription_manager;

import de.portfolio.subscription_manager.service.SubscriptionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class SubscriptionManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SubscriptionManagerApplication.class, args);
	}
}
