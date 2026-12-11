# MVP System Requirements
**Project:** Subscription & Contract Manager API

## 1. Functional Requirements
* **FR-1 (Manage Subscriptions):** Create, view, and cancel subscriptions (`providerName`, `price`, `billingCycle`, `nextBillingDate`, `noticePeriodDays`)
* **FR-2 (Expense Summary):** Calculate total monthly and yearly costs for active subscriptions (`BigDecimal`, rounded to 2 decimal places)
* **FR-3 (Deadline Alerts):** A daily scheduled job (`@Scheduled`) marks active subscriptions as `EXPIRING_SOON` if the cancellation deadline (`nextBillingDate - noticePeriodDays`) is within 7 days

## 2. Technical Requirements
* **TR-1:** Java 21, Spring Boot, PostgreSQL, and Liquibase (`ddl-auto: validate`)
* **TR-2:** Single-command local startup via `docker-compose up`
* **TR-3:** Unit tests (JUnit 5) for expense calculations and deadline logic
