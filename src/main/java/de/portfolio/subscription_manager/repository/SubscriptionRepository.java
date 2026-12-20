package de.portfolio.subscription_manager.repository;

import de.portfolio.subscription_manager.model.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
