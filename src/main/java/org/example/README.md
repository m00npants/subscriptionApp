📄 Subscriber Management System
Overview
This Java-based system provides a modular and extensible framework for managing subscribers, their subscription plans, and related operations. It leverages object-oriented principles and functional interfaces to enable flexible filtering and actions on subscriber data.
🧩 Architecture Summary
The system is composed of the following key components:
1. Subscriber
   Represents an individual subscriber with attributes:
- id: Unique identifier
- email: Contact email
- plan: Subscription plan (FREE, BASIC, PRO)
- active: Status flag
- monthsRemaining: Remaining months on the subscription
2. Plan (Enum)
   Defines available subscription tiers:
- FREE
- BASIC
- PRO
3. SubscriberDAO
   Handles data access operations:
- save(Subscriber): Persists a subscriber
- findAll(): Retrieves all subscribers
- findById(int): Finds a subscriber by ID
4. SubscriberProcessor
   Provides business logic for filtering and applying actions:
- findSubscribers(List<Subscriber>, SubscriberFilter): Returns subscribers matching a filter
- applyToMatching(List<Subscriber>, SubscriberFilter, SubscriberAction): Applies an action to filtered subscribers
5. SubscriberFilter (Functional Interface)
   Defines a predicate for filtering:
- matches(Subscriber): Returns true if the subscriber meets the condition
6. SubscriberAction (Functional Interface)
   Defines an operation to perform:
- run(Subscriber): Executes an action on a subscriber
  🛠️ Usage Exampl


```mermaid
flowchart TD
    A[SubscriberDAO] -->|save, findAll, findById| B[Subscriber]
    B --> C[Plan Enum]
    D[SubscriberProcessor] -->|findSubscribers| B
    D -->|applyToMatching| B
    D --> E[SubscriberFilter]
    D --> F[SubscriberAction]
    E -->|matches| B
    F -->|run| B

```
```mermaid
classDiagram
    direction LR

    class Subscriber {
        -id: int
        -email: String
        -plan: Plan
        -active: boolean
        -monthsRemaining: int
    }

    class Plan {
        <<enumeration>>
        FREE
        BASIC
        PRO
    }

    class SubscriberDAO {
        +save(subscriber: Subscriber): void
        +findAll(): List~Subscriber~
        +findById(id: int): Optional~Subscriber~
    }

    class SubscriberFilter {
        <<functionalinterface>>
        +matches(subscriber: Subscriber): boolean
    }

    class SubscriberAction {
        <<functionalinterface>>
        +run(subscriber: Subscriber): void
    }

    class SubscriberProcessor {
        +findSubscribers(list: List~Subscriber~, filter: SubscriberFilter): List~Subscriber~
        +applyToMatching(list: List~Subscriber~, filter: SubscriberFilter, action: SubscriberAction): List~Subscriber~
    }

    Subscriber --> Plan
    SubscriberDAO --> Subscriber
    SubscriberProcessor ..> SubscriberFilter
    SubscriberProcessor ..> SubscriberAction
```