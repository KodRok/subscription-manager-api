package de.portfolio.subscription_manager.model.dto.request;

import de.portfolio.subscription_manager.enums.BillingCycle;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SubscriptionRequest(
        @NotBlank
        String providerName,

        @NotNull
        @PositiveOrZero
        BigDecimal price,

        @NotNull
        BillingCycle billingCycle,

        @NotNull
        @FutureOrPresent
        LocalDate nextBillingDate,

        @NotNull
        @PositiveOrZero
        Integer noticePeriodDays
) {


}
