# Electronic Store Microservices (Redis Edition)

This is a microservices-based Electronic Store application using Spring Boot, Redis for caching, and React for the frontend.

## Architecture

- **Backend**: Java 21, Spring Boot 3.3.x, Maven Multi-module
- **Frontend**: React 18, Vite, Material UI
- **Discovery**: Eureka Server
- **Gateway**: Spring Cloud Gateway
- **Database**: MySQL 8.0
- **Cache**: Redis 7

## Modules

- `discovery-service`: Eureka Server (Port 8761)
- `api-gateway`: API Gateway (Port 8080)
- `product-service`: Product Management (Port 8081)
- `order-service`: Order Management (Port 8082)
- `customer-service`: Customer Management (Port 8083)
- `inventory-service`: Inventory Management (Port 8084)
- `payment-service`: Payment Management (Port 8085)
- `email-service`: Email Notification (Port 8086)

## Prerequisites

- Java 21+
- Docker & Docker Compose
- Node.js & npm

## Running the Application

### 1. Start Infrastructure

Start MySQL and Redis:

```bash
docker compose up -d
```

### 2. Build Services

```bash
mvn clean package -DskipTests
```

### 3. Run Services

You can run each service using the Spring Boot Maven plugin or by running the JARs.

Start Discovery Service first, then API Gateway, then others.

```bash
# Terminal 1
mvn -pl discovery-service spring-boot:run

# Terminal 2
mvn -pl api-gateway spring-boot:run

# Terminal 3
mvn -pl product-service spring-boot:run
```

### 4. Run Frontend

```bash
cd frontend
npm install
npm run dev
```

Access the UI at http://localhost:5173

## API Endpoints

Through the Gateway (localhost:8080):

- `GET /products`
- `POST /products`
- `GET /health` (Gateway Actuator)

Redis caching is enabled for `GET /products`.
