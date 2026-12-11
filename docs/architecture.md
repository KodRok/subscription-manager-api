# System Architecture & Database Schema

## Backend Flow
```mermaid
flowchart LR
    Client([REST Client / Swagger]) --> Controller[REST Controllers]
    Controller --> Service[Service Layer + Scheduler]
    Service --> Repo[Spring Data JPA]
    Repo --> DB[(PostgreSQL)]
```

## Database Schema (ER-Diagram)
```mermaid
erDiagram
    USERS ||--o{ SUBSCRIPTIONS : "owns"

    USERS {
        bigint id PK
        varchar email UK "NOT NULL"
        varchar password_hash "NOT NULL"
        varchar full_name "NOT NULL"
        timestamptz created_at
    }

    SUBSCRIPTIONS {
        bigint id PK
        bigint user_id FK
        varchar provider_name "NOT NULL"
        numeric price "NOT NULL (DECIMAL 10,2)"
        varchar billing_cycle "MONTHLY | YEARLY"
        date next_billing_date "NOT NULL"
        int notice_period_days "NOT NULL"
        varchar status "ACTIVE | EXPIRING_SOON | CANCELLED"
        timestamptz created_at
    }
```
