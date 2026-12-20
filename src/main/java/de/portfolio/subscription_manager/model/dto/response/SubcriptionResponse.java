package de.portfolio.subscription_manager.model.dto.response;

import de.portfolio.subscription_manager.enums.BillingCycle;
import de.portfolio.subscription_manager.enums.SubscriptionStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SubcriptionResponse(
        Long id,
        String providerName,
        BigDecimal price,
        BillingCycle billingCycle,
        LocalDate nextBillingDate,
        Integer noticePeriodDays,
        LocalDate cancellationDeadline,
        SubscriptionStatus status
) {
}
