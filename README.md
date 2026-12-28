# Murmur

### A messaging platform built to learn System Design and Software Architecture

![Java](https://img.shields.io/badge/Java-27-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-336791)
![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)
![Purpose](https://img.shields.io/badge/Purpose-Educational-purple)

**Murmur** is a messaging application inspired by platforms such as WhatsApp. It is being developed as an educational project with a strong focus on **System Design, Software Architecture, Backend Engineering, and Distributed Systems**.

The main goal is not simply to build a working messaging application. It is to understand how to design, structure, implement, test, and evolve a backend system while making deliberate architectural decisions.

The project starts with a modular monolith and a relatively simple messaging use case. Its architecture is designed to make future evolution possible without introducing unnecessary complexity too early.

---

## Table of Contents

- [Project Philosophy](#project-philosophy)
- [Learning Objectives](#learning-objectives)
- [Functional Scope](#functional-scope)
- [Technology Stack](#technology-stack)
- [Architecture Overview](#architecture-overview)
- [Hexagonal Architecture](#hexagonal-architecture)
- [Project Structure](#project-structure)
- [Domain Model](#domain-model)
- [Database Design](#database-design)
- [API Overview](#api-overview)
- [Message Lifecycle](#message-lifecycle)
- [Pagination](#pagination)
- [Message Moderation](#message-moderation)
- [Design Principles](#design-principles)
- [Testing Strategy](#testing-strategy)
- [Running the Project](#running-the-project)
- [Future Improvements](#future-improvements)
- [System Design Topics](#system-design-topics)
- [Educational Disclaimer](#educational-disclaimer)

---

# Project Philosophy

Murmur is developed around one central idea:

> Understand the architectural decisions behind a system, not just how to make the code work.

Many backend tutorials focus on implementing endpoints and connecting a database. Murmur takes a broader approach by exploring questions such as:

- How should application responsibilities be separated?
- How can business logic remain independent of frameworks?
- How should data access be abstracted?
- How should a messaging domain be modeled?
- How should a system evolve from a monolith to a distributed architecture?
- What happens when the number of users and messages increases?
- Which bottlenecks appear as the application scales?
- When should a technology such as Redis, Kafka, or a message broker actually be introduced?

The project favors **understanding over premature optimization**.

Instead of introducing distributed infrastructure from day one, Murmur begins with a modular backend and progressively explores the trade-offs involved in scaling it.

# Learning Objectives

The project is intended to explore several areas of backend engineering.

| Area                  | Learning objectives                                               |
| --------------------- | ----------------------------------------------------------------- |
| Software Architecture | Hexagonal architecture, modular monoliths, separation of concerns |
| Domain Modeling       | Entities, value objects, domain invariants, business rules        |
| Spring Boot           | Dependency injection, REST controllers, configuration             |
| Persistence           | PostgreSQL, JPA, database constraints, migrations                 |
| API Design            | REST conventions, DTOs, validation, pagination                    |
| Testing               | Unit tests, integration tests, architectural boundaries           |
| System Design         | Scalability, availability, consistency, performance               |
| Distributed Systems   | Real-time communication, messaging, event-driven architecture     |
| Performance           | Query optimization, indexing, pagination, caching                 |

# Functional Scope

## Current MVP

The initial version focuses on the fundamental messaging experience.

| Feature         | Description                                                    |
| --------------- | -------------------------------------------------------------- |
| User management | Create and retrieve users                                      |
| Conversations   | Create and retrieve conversations                              |
| Participants    | Associate users with conversations                             |
| Text messages   | Send and retrieve messages                                     |
| Message history | Retrieve messages using pagination                             |
| Moderation      | Reject empty messages and messages containing prohibited words |
| Persistence     | Store application data in PostgreSQL                           |

The MVP intentionally avoids introducing features that would distract from the initial architectural objectives.

## Out of Scope for the Initial MVP

- Authentication and authorization
- File and media sharing
- Group administration
- Push notifications
- Message reactions
- Read receipts
- Message editing and deletion
- End-to-end encryption
- Multi-region deployment

These features may be explored as the project evolves.

---

# Technology Stack

| Technology      | Responsibility                  |
| --------------- | ------------------------------- |
| Java            | Main programming language       |
| Spring Boot     | Application framework           |
| Spring Web MVC  | REST API                        |
| Spring Data JPA | Persistence abstraction         |
| Hibernate       | ORM implementation              |
| PostgreSQL      | Relational database             |
| Flyway          | Database schema migrations      |
| MapStruct       | Object mapping                  |
| Lombok          | Boilerplate reduction           |
| Maven           | Build and dependency management |
| JUnit           | Automated testing               |

The technology stack is intentionally conventional. This allows the project to focus on architectural concepts rather than framework complexity.

---

# Architecture Overview

Murmur follows a **modular monolith architecture** organized around business capabilities.

The application is divided into modules with explicit responsibilities and dependency boundaries.

```mermaid
flowchart TB
    Client["Client Applications"]

    subgraph Application["Murmur Backend"]
        REST["REST API"]
        CORE["Core Modules"]
        PERSISTENCE["PostgreSQL Persistence"]

        REST --> CORE
        PERSISTENCE -.->|Implements output ports| CORE
    end

    DB[("PostgreSQL")]

    Client --> REST
    PERSISTENCE --> DB
```

The main architectural components are:

- **REST API:** exposes HTTP endpoints and translates external requests into application use cases.
- **Core:** contains domain models, application services, and ports.
- **Persistence:** implements the output ports using PostgreSQL and Spring Data JPA.
- **Database:** stores users, conversations, participants, messages, and moderation data.

The core does not depend on the persistence implementation or the REST framework.

## Why a Modular Monolith?

A modular monolith provides several advantages during the initial development stages:

- Simpler deployment and local development.
- No network communication between internal modules.
- Easier debugging and testing.
- Explicit business boundaries.
- Lower operational complexity.
- A foundation for exploring service extraction later.

A modular monolith is not an architectural compromise. It is a deliberate starting point.

---

# Hexagonal Architecture

Murmur uses Hexagonal Architecture, also known as Ports and Adapters.

The objective is to isolate business logic from infrastructure details.

```mermaid
flowchart TB
    subgraph Infrastructure["Infrastructure"]
        REST["REST Controllers"]
        DB["PostgreSQL Adapters"]
    end

    subgraph Core["Core - Messaging"]
        IN["Input Ports"]
        APP["Application Services"]
        DOMAIN["Domain Models"]
        OUT["Output Ports"]

        IN --> APP
        APP --> DOMAIN
        APP --> OUT
    end

    REST --> IN
    DB -.->|Implements| OUT
```

## Input Ports

Input ports define the operations that the application exposes to external adapters.

Examples:

- `CreateConversationUseCase`
- `GetConversationUseCase`
- `SendMessageUseCase`
- `GetConversationMessagesUseCase`
- `MessageModerationUseCase`

REST controllers depend on these interfaces rather than directly invoking application service implementations.

## Output Ports

Output ports define the infrastructure capabilities required by the application.

Examples:

- `MessageOutputPort`
- `ConversationOutputPort`
- `UserMessageOutputPort`
- `BlockedWordOutputPort`

The persistence module implements these interfaces.

## Application Services

Application services orchestrate business operations.

For example, `SendMessageService` coordinates:

1. Sender existence verification.
2. Conversation existence verification.
3. Participant verification.
4. Message moderation.
5. Message persistence.

The application service does not need to know whether the message is stored in PostgreSQL, another database, or an external storage system.

## Dependency Rule

The most important rule is:

**Dependencies point towards the core.**

```mermaid
flowchart LR
    REST["REST API"]
    PERSISTENCE["Persistence"]
    CORE["Core"]

    REST --> CORE
    PERSISTENCE --> CORE

    style CORE fill:#d1fae5,stroke:#059669,color:#064e3b
```

The core must not depend on Spring Boot, Hibernate, PostgreSQL, or REST-specific classes.

This makes the business logic easier to test and potentially reusable through different delivery mechanisms.

---

# Project Structure

The repository is organized as a Maven multi-module project.

```text
murmur-back-end/
│
├── pom.xml
│
├── core/
│   ├── murmur-messaging/
│   │   └── src/
│   │       ├── main/java/org/anthony/murmur/messaging/
│   │       │   ├── application/
│   │       │   │   ├── port/
│   │       │   │   │   ├── in/
│   │       │   │   │   └── out/
│   │       │   │   └── service/
│   │       │   └── domain/
│   │       │       ├── model/
│   │       │       └── exception/
│   │       └── test/
│   │
│   └── murmur-user/              # Planned core module
│
├── infrastructure/
│   └── database/
│       └── murmur-persistence-postgres/
│           └── src/
│               └── main/
│                   ├── java/org/anthony/murmur/persistence/postgres/
│                   │   ├── adapter/
│                   │   ├── entity/
│                   │   ├── mapper/
│                   │   └── repository/
│                   └── resources/
│                       └── db/migration/
│
├── apis/
│   └── murmur-rest-api/
│       └── src/
│           └── main/java/org/anthony/murmur/api/restapi/
│               ├── common/
│               └── messaging/
│                   ├── config/
│                   ├── controller/
│                   ├── dto/
│                   └── mapper/
│
└── flows/
    └── murmur-websocket/          # Planned real-time delivery module
```

The tree illustrates the current organization and planned architectural extensions. The exact modules included in the Maven reactor are defined by the root `pom.xml`.

## Module Responsibilities

| Module                        | Responsibility                            |
| ----------------------------- | ----------------------------------------- |
| `murmur-messaging`            | Messaging domain and application logic    |
| `murmur-user`                 | Planned user domain and application logic |
| `murmur-persistence-postgres` | PostgreSQL persistence adapters           |
| `murmur-rest-api`             | HTTP API and request/response mapping     |
| `murmur-websocket`            | Planned real-time communication           |

The separation between User and Messaging is intentional.

Messaging stores user identifiers as references rather than owning the User domain model. This avoids coupling the messaging domain to the internal representation of users.

---

# Domain Model

The initial domain revolves around four main concepts:

- User
- Conversation
- Conversation Participant
- Message

```mermaid
erDiagram
    USER ||--o{ CONVERSATION_PARTICIPANT : participates
    CONVERSATION ||--o{ CONVERSATION_PARTICIPANT : contains
    CONVERSATION ||--o{ MESSAGE : contains
    USER ||--o{ MESSAGE : sends

    USER {
        UUID id PK
        string username
        string email
        timestamp created_at
    }

    CONVERSATION {
        UUID id PK
        UUID created_by FK
        timestamp created_at
    }

    CONVERSATION_PARTICIPANT {
        UUID conversation_id PK, FK
        UUID participant_id PK, FK
    }

    MESSAGE {
        UUID id PK
        UUID sender_id FK
        UUID conversation_id FK
        text content
        bigint timestamp
    }
```

## User

A user represents an account in the application.

The initial model contains:

- Unique identifier.
- Username.
- Email.
- Creation timestamp.

## Conversation

A conversation represents a communication space between participants.

It contains:

- A unique identifier.
- The identifier of its creator.
- Its creation timestamp.
- A collection of participant identifiers.

Messages are not embedded in the Conversation domain object.

This is an intentional modeling decision: a conversation can contain thousands or millions of messages, and retrieving its metadata should not require loading its entire message history.

## Message

A message represents a text communication sent by a user inside a conversation.

It contains:

- Unique identifier.
- Sender identifier.
- Conversation identifier.
- Text content.
- Timestamp.

The database enforces the relationship between a message sender and the participants of its conversation.

---

# Database Design

PostgreSQL is used as the primary relational database.

The initial schema contains:

- `users`
- `conversations`
- `conversation_participants`
- `messages`
- `blocked_words`

## Important Database Constraints

The schema uses database constraints to protect data integrity.

Examples include:

- Primary keys based on UUIDs.
- Unique usernames and email addresses.
- Foreign keys between users and conversations.
- Composite primary keys for conversation participants.
- A composite foreign key ensuring that a message sender belongs to the corresponding conversation.
- Non-empty message content.
- Non-empty blocked words.

These constraints are important because application-level validation alone cannot guarantee data integrity.

## Message Relationship

One particularly important constraint is:

```sql
FOREIGN KEY (conversation_id, sender_id)
  REFERENCES conversation_participants (conversation_id, participant_id)
```

This ensures that a message cannot be associated with a sender who is not a participant in the conversation.

The database therefore acts as a final integrity boundary.

## Database Migrations

Flyway manages schema evolution.

Migrations are version-controlled and executed when the application starts.

Example:

```text
db/
└── migration/
    ├── V1.0.0__init.sql
    └── ...
```

Database changes should be introduced through new migrations rather than manually modifying an existing schema.

---

# API Overview

The initial application exposes a REST API.

Base path:

```text
/api
```

## Users

| Method | Endpoint          | Description     |
| ------ | ----------------- | --------------- |
| POST   | `/api/users`      | Create a user   |
| GET    | `/api/users`      | Retrieve users  |
| GET    | `/api/users/{id}` | Retrieve a user |

## Conversations

| Method | Endpoint                  | Description                    |
| ------ | ------------------------- | ------------------------------ |
| POST   | `/api/conversations`      | Create a conversation          |
| GET    | `/api/conversations/{id}` | Retrieve conversation metadata |

## Messages

| Method | Endpoint                                       | Description                 |
| ------ | ---------------------------------------------- | --------------------------- |
| POST   | `/api/conversations/{conversationId}/messages` | Send a message              |
| GET    | `/api/conversations/{conversationId}/messages` | Retrieve paginated messages |

## Example: Create a Conversation

```http
POST /api/conversations
Content-Type: application/json
```

```json
{
    "creatorId": "11111111-1111-1111-1111-111111111111",
    "participantIds": ["22222222-2222-2222-2222-222222222222"]
}
```

The creator must also be included in the conversation's participant list by the application logic.

## Example: Send a Message

```http
POST /api/conversations/aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa/messages
Content-Type: application/json
```

```json
{
    "senderId": "11111111-1111-1111-1111-111111111111",
    "content": "Hello Bob!"
}
```

The conversation identifier is provided in the URL rather than duplicated in the request body.

This avoids having two potentially conflicting sources of truth.

---

# Message Lifecycle

Sending a message is a business operation, not simply a database insert.

The application performs several checks before persisting the message.

```mermaid
flowchart TD
    A["HTTP POST Request"] --> B["MessageController"]
    B --> C["SendMessageUseCase"]
    C --> D{"Does sender exist?"}
    D -->|No| E["Reject request"]
    D -->|Yes| F{"Does conversation exist?"}
    F -->|No| E
    F -->|Yes| G{"Is sender a participant?"}
    G -->|No| E
    G -->|Yes| H["Message Moderation"]
    H --> I{"Is message approved?"}
    I -->|No| E
    I -->|Yes| J["MessageOutputPort"]
    J --> K["PostgreSQL Adapter"]
    K --> L[("Database")]
    L --> M["Return persisted message"]
```

This flow illustrates the separation between:

- HTTP concerns.
- Application orchestration.
- Business rules.
- Persistence infrastructure.

The controller does not implement the business validation itself.

---

# Pagination

Message history can grow indefinitely.

Returning every message in a conversation would create unnecessary database load, network traffic, and memory consumption.

Murmur therefore uses pagination.

Example:

```http
GET /api/conversations/{conversationId}/messages?page=0&size=50
```

The persistence layer uses Spring Data pagination, while the core uses framework-independent pagination models.

This separation prevents Spring Data types from leaking into the domain and application layers.

## Pagination Response

The REST API exposes the message collection as the response body and pagination metadata through HTTP headers.

Example response body:

```json
[
    {
        "id": "cccccccc-cccc-cccc-cccc-cccccccccccc",
        "senderId": "22222222-2222-2222-2222-222222222222",
        "conversationId": "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa",
        "content": "Hello Alice!",
        "timestamp": 1760000001000
    }
]
```

Example headers:

```http
X-Page-Number: 0
X-Page-Size: 50
X-Total-Elements: 2
X-Total-Pages: 1
X-Number-Of-Elements: 2
X-First: true
X-Last: true
```

A Spring `ResponseBodyAdvice` handles the HTTP representation of paginated responses.

This keeps pagination presentation logic outside individual controllers.

---

# Message Moderation

Murmur includes a basic message moderation mechanism.

The moderation process is separated from message persistence.

The initial implementation supports:

- Rejecting empty or blank messages.
- Checking message content against a list of prohibited words.
- Returning a moderation result with an approval status and an optional reason.

The list of prohibited words is persisted in PostgreSQL.

This is intentionally a simple first implementation. More advanced moderation mechanisms could be explored later.

---

# Design Principles

The following principles guide the implementation.

## 1. Separation of Concerns

Each module and layer has a clearly defined responsibility.

Controllers should not contain business logic. Persistence adapters should not decide business rules. Domain models should not depend on infrastructure frameworks.

## 2. Dependency Inversion

The application depends on abstractions.

Infrastructure implementations depend on the core's output ports.

## 3. Framework Independence

The domain and application layers should remain independent of Spring Boot, Hibernate, and PostgreSQL.

## 4. Explicit Domain Invariants

Important business constraints should be enforced as close to the domain as possible, with database constraints providing additional protection.

## 5. Avoid Premature Optimization

Technologies such as Redis, Kafka, and distributed caches should only be introduced when there is a concrete requirement or a specific system design concept to explore.

## 6. Design for Evolution

The architecture should allow new delivery mechanisms and infrastructure implementations without rewriting the business domain.

---

# Testing Strategy

Testing is an important part of the project's educational objectives.

The initial testing strategy focuses on several levels.

| Test type                     | Purpose                                        |
| ----------------------------- | ---------------------------------------------- |
| Unit tests                    | Validate domain rules and application services |
| Mapper tests                  | Verify object conversions                      |
| Persistence integration tests | Validate database adapters and queries         |
| REST integration tests        | Validate HTTP contracts and request validation |

## Unit Tests

The core should be testable without starting Spring or connecting to PostgreSQL.

Output ports can be mocked to isolate application services.

For example, `SendMessageService` can be tested by controlling:

- Whether a sender exists.
- Whether a conversation exists.
- Whether the sender is a participant.
- Whether moderation approves the message.
- Whether persistence is invoked.

## Integration Tests

Integration tests should validate the actual behavior of infrastructure components.

Examples:

- Database constraints.
- JPA mappings.
- Flyway migrations.
- Pagination queries.
- REST request validation.

---

# Running the Project

## Prerequisites

- Java (matching the version configured in the root Maven POM).
- Maven.
- PostgreSQL.
- A configured application database.

## Build

From the repository root:

```bash
mvn clean install
```

## Run

The REST API module contains the Spring Boot application entry point.

From the repository root, the application can be started using the Maven Spring Boot plugin with the appropriate module selection and configuration.

Example:

```bash
mvn -pl apis/murmur-rest-api -am spring-boot:run
```

The database connection must be configured before starting the application.

Example configuration:

```yaml
spring:
    datasource:
        url: jdbc:postgresql://localhost:5432/murmur
        username: ${DB_USERNAME}
        password: ${DB_PASSWORD}

    jpa:
        hibernate:
            ddl-auto: validate

    flyway:
        enabled: true
```

Database credentials should be supplied through environment-specific configuration rather than committed to the repository.

---

# Future Improvements

Murmur is intended to evolve progressively.

The following topics represent potential future milestones, not necessarily implemented features.

## Phase 1 — Complete the Modular Monolith

- Complete user management.
- Finish messaging use cases.
- Improve exception handling.
- Add comprehensive unit and integration tests.
- Improve API documentation.
- Add WebSocket-based real-time communication.

## Phase 2 — Real-Time Messaging

Explore:

- WebSocket connections.
- Connection lifecycle management.
- Message broadcasting.
- Conversation subscriptions.
- Multiple concurrent clients.
- Reconnection strategies.
- Delivery guarantees.

Potential architecture:

```mermaid
flowchart LR
    A["Client A"] --> WS["WebSocket Gateway"]
    B["Client B"] --> WS
    WS --> APP["Messaging Application"]
    APP --> DB[("PostgreSQL")]
    APP --> WS
    WS --> A
    WS --> B
```

## Phase 3 — Performance and Scalability

Explore:

- Database indexing.
- Query optimization.
- Connection pooling.
- Caching with Redis.
- Load testing.
- Horizontal scaling.
- Stateless application instances.

## Phase 4 — Distributed Architecture

Explore the trade-offs involved in introducing:

- Message brokers such as Kafka or RabbitMQ.
- Event-driven communication.
- Independent services.
- Service discovery.
- Distributed tracing.
- Idempotency.
- Eventual consistency.
- Outbox pattern.
- Retry strategies and dead-letter queues.

## Phase 5 — Reliability and Security

Explore:

- Authentication and authorization.
- Rate limiting.
- End-to-end encryption.
- Observability and metrics.
- Centralized logging.
- Fault tolerance.
- Backup and recovery.
- High availability.

The goal is to understand not only how to implement these technologies, but also **why, when, and at what cost they should be introduced**.

---

# System Design Topics

Murmur provides a practical environment for studying common system design questions.

| Topic               | Questions to explore                                           |
| ------------------- | -------------------------------------------------------------- |
| Scalability         | How can the system support millions of users?                  |
| Availability        | What happens when a database instance becomes unavailable?     |
| Consistency         | How do multiple clients observe message updates?               |
| Ordering            | How should message ordering be guaranteed?                     |
| Reliability         | How can messages avoid being lost?                             |
| Idempotency         | How should duplicate message submissions be handled?           |
| Concurrency         | What happens when multiple users send messages simultaneously? |
| Persistence         | How should a large message history be stored and queried?      |
| Caching             | Which data should be cached, and how should it be invalidated? |
| Real-time delivery  | How can messages be delivered to connected clients?            |
| Distributed systems | How should multiple application instances communicate?         |
| Observability       | How can failures and performance bottlenecks be identified?    |

These questions are part of the learning process and can lead to dedicated architectural experiments.

---

# Educational Disclaimer

**Murmur is an educational project focused on learning System Design and Software Architecture.**

It is not intended to be a production-ready replacement for established messaging platforms.

Architectural choices are made to explore real-world engineering concepts, understand trade-offs, and progressively improve the system.

Some implementations may be deliberately simplified to make a particular concept easier to study.

The project values:

- Understanding architectural trade-offs.
- Writing maintainable code.
- Learning through implementation.
- Exploring alternative designs.
- Documenting engineering decisions.
- Improving the system incrementally.

The ultimate objective is to build a messaging platform while developing a deeper understanding of how modern backend systems are designed and scaled.

---

# Final Note

Murmur is an ongoing engineering and learning journey.

The project starts small, with a modular monolith and a clear separation of responsibilities, and progressively explores the challenges of building a reliable, scalable, and real-time messaging system.

**Build it. Understand it. Challenge its architecture. Scale it.**
