# Car Workshop

Ett REST API för en bilverkstad byggt med Spring Boot, Spring Data JPA och H2.

## Starta projektet

Kör följande kommando i terminalen:

```powershell
.\mvnw.cmd spring-boot:run
```

Projektet startar på `http://localhost:8080`.

## Endpoints

1. POST /customers
2. GET /customer-id?name=Anna
3. GET /customers
4. POST /vehicles
5. GET /vehicles
6. GET /vehicles-by-brand?brand=Volvo
7. POST /addvehicletocustomer?customerId=1&vehicleId=1
8. PUT /vehicles/1/brand?brand=Saab
9. GET /vehicle-brand-info



## Teknik

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database

Databasen är tillfällig och återställs när programmet startas om.