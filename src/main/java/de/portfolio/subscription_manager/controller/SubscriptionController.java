package de.portfolio.subscription_manager.controller;

import de.portfolio.subscription_manager.model.entity.Subscription;
import de.portfolio.subscription_manager.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;


    @GetMapping("/{id}")
    public Subscription getSubscription(@PathVariable("id") Long id) {
        return service.getSubscription(id);
    }


}
