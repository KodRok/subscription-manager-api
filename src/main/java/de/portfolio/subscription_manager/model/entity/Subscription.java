package de.portfolio.subscription_manager.model.entity;

import de.portfolio.subscription_manager.enums.BillingCycle;
import de.portfolio.subscription_manager.enums.SubscriptionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "subscriptions")
@Getter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "provider_name", nullable = false)
    private String providerName;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "billing_cycle", nullable = false, length = 20)
    private BillingCycle billingCycle;

    @Column(name = "next_billing_date", nullable = false)
    private LocalDate nextBillingDate;

    @Column(name = "notice_period_days", nullable = false)
    private Integer noticePeriodDays;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private SubscriptionStatus status = SubscriptionStatus.ACTIVE;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "providerName = " + providerName + ", " +
                "price = " + price + ", " +
                "billingCycle = " + billingCycle + ", " +
                "noticePeriodDays = " + noticePeriodDays + ", " +
                "nextBillingDate = " + nextBillingDate + ")";
    }
}

