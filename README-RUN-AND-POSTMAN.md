# Service Discovery Project (Corrected)

This project contains four independent Spring Boot applications:

| Application | Port | Purpose |
|---|---:|---|
| Eureka Server | 8761 | Service registry |
| Inventory Service | 8082 | Checks product availability |
| Order Service | 8083 | Calls Inventory Service using OpenFeign and Eureka |
| API Gateway | 9090 | Routes requests to services using service discovery |

## Requirements

- JDK 17 or later (the project is configured for Java 17; use a compatible JDK)
- Internet access on the first Maven Wrapper build so Maven can download dependencies
- IntelliJ IDEA, Eclipse, or another Java IDE
- Postman (optional; a ready-made collection is included)

## Run the applications

Run each application in a separate IDE run configuration or terminal. Start them in this order:

1. `eureka-server/src/main/java/com/example/EurekaServerApplication.java`
2. `inventory-service/src/main/java/com/example/InventoryServiceApplication.java`
3. `order-service/src/main/java/com/example/OrderServiceApplication.java`
4. `api-gateway/src/main/java/com/example/ApiGatewayApplication.java`

Wait for each application to finish starting before starting the next one.

### Run from Windows terminal

Open a terminal in each module directory and run its Maven wrapper:

```bat
mvnw.cmd spring-boot:run
```

If Windows says `mvnw.cmd` is not recognized, make sure the terminal's current directory is the module directory containing `mvnw.cmd`.

## Verify Eureka

Open `http://localhost:8761` in a browser. After all client applications start, the registry should list `INVENTORY-SERVICE`, `ORDER-SERVICE`, and `API-GATEWAY`.

## Test using Postman

1. Open Postman.
2. Select **Import**.
3. Select `Service-Discovery-Postman-Collection.json` from this folder.
4. Run the requests in the imported collection. All requests are GET requests and do not need a body.

Important test URLs and expected responses:

| Method | URL | Expected response |
|---|---|---|
| GET | `http://localhost:8082/inventory/50` | `AVAILABLE` |
| GET | `http://localhost:8082/inventory/150` | `OUT_OF_STOCK` |
| GET | `http://localhost:8082/inventory/0` | `INVALID PRODUCT ID` |
| GET | `http://localhost:8083/order/50` | `ORDER PLACED` |
| GET | `http://localhost:8083/order/150` | `OUT_OF_STOCK` |
| GET | `http://localhost:8083/order/0` | `INVALID PRODUCT ID` |
| GET | `http://localhost:9090/inventory/50` | `AVAILABLE` |
| GET | `http://localhost:9090/order/50` | `ORDER PLACED` |

## Notes

- The uploaded ZIP had no `src` folders. The Java classes and `application.properties` files were rewritten from this README and the Postman collection, so they may differ from the originals.
- This rebuilt project has not been compiled or run.
- Product IDs 1 to 100 are available, IDs above 100 are out of stock, and IDs of 0 or less are invalid.
