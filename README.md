# Fleetio Platform

Fleetio Platform is a REST API for listing fleet vehicles and recording maintenance requests. The `fleet` context owns vehicle and service records, while `maintenance` owns service requests and checks the target vehicle through the fleet facade.

## Run locally

Use JDK 27 and MySQL 8 or later. The default `dev` profile uses the `fleetio` database. Run `./mvnw.cmd spring-boot:run` on Windows or `sh ./mvnw spring-boot:run` on Unix. Swagger UI is available at `/swagger-ui/index.html`.

The development profile inserts the sample Toyota Hilux (`KLM-284`) if that license plate is absent.

## API

| Method and path | Behavior |
|---|---|
| `GET /api/v1/vehicles` | Lists vehicles and their recorded maintenance data. |
| `POST /api/v1/vehicles/{vehicleId}/maintenance-requests` | Creates a maintenance request for an existing vehicle and returns HTTP 201. |

The request body accepts `serviceMileage`, `maintenanceType` (`PREVENTIVE`, `CORRECTIVE`, or `OVERHAUL`), and `requestedAt` as an ISO 8601 local date and time. A preventive request returns HTTP 409 if its proposed service mileage is below the last service mileage plus the configured service interval. Every request requires an existing vehicle. Recording a request leaves the completed service history unchanged.

Error and validation messages support English and Spanish through `Accept-Language`.

## Author

Mel Andree Orellana Rodriguez (`u202116018`)
