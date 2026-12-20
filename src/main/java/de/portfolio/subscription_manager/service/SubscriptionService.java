package de.portfolio.subscription_manager.service;

import de.portfolio.subscription_manager.model.entity.Subscription;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service

public class SubscriptionService{

    public Subscription getSubscription(Long id){

        return Subscription.builder().
                price(BigDecimal.ONE).
                id(1L).
                build();
    }
}