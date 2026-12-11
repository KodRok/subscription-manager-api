# Subscription & Contract Manager API

## A RESTful API for tracking recurring subscriptions and contracts, calculating total expenses and monitoring cancellation deadlines before automatic renewals

### Key Features

* Create, retrieve and cancel subscriptions with custom billing cycles and notice periods
* Accurate calculation of total monthly and yearly recurring costs for active subscriptions using BigDecimal precision
* Daily background scheduler (@Scheduled) that monitors upcoming cancellation deadlines and flags subscriptions within a 7-day window

### Tech Stack

* Java 21, Spring Boot
* PostgreSQL, Liquibase
* JUnit 5
* Docker, Docker Compose, Maven



#### Quick Start (Docker)

```
docker-compose up --build
```


#### Running Tests

```
./mvnw test
```

#### Documentation

_Additional architecture notes and API specifications can be found in the ```/docs directory```_
