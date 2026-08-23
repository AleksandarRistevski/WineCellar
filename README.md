\# WineCellar



WineCellar is a Spring Boot REST API for managing a wine collection.



\## Features



\- Add a new wine

\- Get all wines

\- Get a wine by ID

\- Update an existing wine

\- Update wine stock

\- Delete a wine

\- Input validation

\- Custom error handling



\## Technologies



\- Java 17

\- Spring Boot 3.5.4

\- Spring Web

\- Spring Data JPA

\- Spring Validation

\- H2 Database

\- Maven



\## API Endpoints



\- POST /api/wines

\- GET /api/wines

\- GET /api/wines/{id}

\- PUT /api/wines/{id}

\- PATCH /api/wines/{id}/stock

\- DELETE /api/wines/{id}



\## Run the project



On Windows:



```bash

mvnw.cmd spring-boot:run

```



On macOS/Linux:



```bash

./mvnw spring-boot:run

```



\## Future Improvements



\- PostgreSQL database

\- Service layer

\- More automated tests

\- Docker

\- React frontend

