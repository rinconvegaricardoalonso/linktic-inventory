# Inventory Microservice

This microservice manages inventories for products.

## Summary
- Exposes REST endpoints under `/inventory`:
    - `GET /inventory/obtain/{idProduct}` : get inventory for product (creates zero inventory if product exists)
    - `POST /inventory/update` : update inventory record

- Uses Spring Boot, Spring Data JPA and communicates with Products microservice via `ProductClient` (WebClient).

- Security: internal API Key authentication expected in header `X-API-KEY`.

## Design Patterns Used

### Layered Architecture Pattern
Both microservices (Products and Inventory) follow a layered (n-tier) architecture, separating responsibilities into clear layers.

#### Layers
- Controller Layer:
  - Exposes REST endpoints
  - Handles HTTP requests and responses
- Service Layer
  - Contains business logic
  - Orchestrates operations and validations
- Repository Layer
  - Manages data persistence using Spring Data JPA
- Client Layer
  - Handles inter-service communication using WebClient

#### Benefits
- Separation of concerns
- High maintainability
- Easy testing (unit and integration tests)
- Clear responsibility boundaries

### Repository Pattern
Business logic is encapsulated inside service interfaces and implementations.

#### Implementation
- ProductRepository
- InventoryRepository
- Extends JpaRepository

#### Benefits
- Database-agnostic persistence
- Clean and readable data access
- Enables mocking in unit tests

### Service Pattern
Business logic is encapsulated inside service interfaces and implementations.

#### Implementation
- IProductService → ProductServiceImpl
- IInventoryService → InventoryServiceImpl

#### Benefits
- Decouples controllers from business rules
- Enables easy unit testing with Mockito
- Supports future changes without affecting controllers

### REST Client Pattern (Client-Side Integration)
Inter-service communication is implemented using a dedicated client component.

#### Implementation
- InventoryClient in Products
- ProductClient in Inventory
- Uses Spring WebClient

#### Benefits
- Encapsulates HTTP logic
- Improves readability and reuse
- Simplifies error handling and retries

### Exception Handling Pattern
Custom domain exceptions are used to represent business errors.

#### Examples
- NotFoundException
- ExistingRegistrationException
- GeneralException

#### Handling Strategy
- Centralized exception handling using @ControllerAdvice
- Consistent HTTP responses

#### Benefits
- Clear error semantics
- Consistent API error responses
- Better client-side debugging

### Filter Pattern (Security)
A custom API Key Filter is implemented using Spring Security filters.

#### Implementation
- ApiKeyFilter
- Validates X-API-KEY header before request processing

#### Benefits
- Lightweight service-to-service authentication
- Simple to configure and rotate
- No session management required

### Dependency Injection (IoC)
Spring’s Inversion of Control container manages object creation and wiring.

#### Implementation
- @Autowired
- Constructor injection
- @Bean definitions

#### Benefits
- Loose coupling
- Improved testability
- Cleaner code

## API Versioning Strategy
Recommended Strategy: URI Versioning
- /api/v1/inventory

Future Versions
- /api/v2/inventory

## Future Stability & Scalability Improvements

### Resilience Patterns
Circuit Breaker
- Use Resilience4j
- Prevent cascading failures

### API Gateway
Benefits
- Centralized authentication
- Rate limiting
- Routing and load balancing
- Versioning enforcement

Suggested Tools
- Spring Cloud Gateway
- AWS API Gateway

### Centralized Configuration
Tools
- Spring Cloud Config
- AWS Parameter Store
- HashiCorp Vault

Benefits
- Secure secret management
- Environment-based configuration
- No secrets in code or G

### Deployment Improvements
Container Orchestration
- Kubernetes
- ECS / EKS

CI/CD
- GitHub Actions
- Automated tests & scans

## How to run
- Build: `mvn clean package`
- Run: `mvn spring-boot:run` or run the jar under `target`.

## Tests
- Unit tests with JUnit5 and Mockito located under `src/test/java`.
- Integration test uses an in-memory database (H2) under `src/test/java/.../integration`.

## Notes
- Ensure Products service URL and API key are configured in `application.yaml`.

## General architecture
flowchart LR
Client[Client / Swagger / Postman]

    subgraph Docker Network
        InventoryMS[Inventory Microservice<br/>Port 8081]
        InventoryDB[(MySQL<br/>Inventory DB)]
    end

    ProductsDB[(MySQL<br/>Products DB)]

    Client -->|HTTP + API Key| InventoryMS
    InventoryMS -->|HTTP (WebClient) + API Key| ProductsMS

    InventoryMS --> InventoryDB

## Inventory Microservice Component
flowchart TB
Controller[InventoryController]
Service[IInventoryService]
ServiceImpl[InventoryServiceImpl]
Repo[InventoryRepository]
Client[ProductClient]

    Controller --> Service
    Service --> ServiceImpl
    ServiceImpl --> Repo
    ServiceImpl --> Client

## Security (API Key Flow)
sequenceDiagram
participant Client
participant Filter as ApiKeyFilter
participant Controller

    Client->>Filter: Request + X-API-KEY
    alt API Key valid
        Filter->>Controller: Continue request
        Controller-->>Client: 200 OK
    else API Key invalid
        Filter-->>Client: 401 / 403
    end

## Docker Compose
flowchart LR
subgraph Docker
Inventory[inventory:8081]
InventoryDB[(mysql-inventory)]
end

    Inventory --> InventoryDB
    Inventory --> Products 
