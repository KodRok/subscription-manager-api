package de.portfolio.subscription_manager.model.dto.response;

import java.math.BigDecimal;

public record ExpenseSummaryResponse(
        BigDecimal totalMonthlyCost,
        BigDecimal totalYearlyCost,
        Integer activeSubscriptionsCount
) {
}
