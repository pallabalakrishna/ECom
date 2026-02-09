# E-commerce Backend (Spring Boot + Oracle + JWT)

## Prereqs
- Java 17
- Maven 3.8+
- Oracle DB (local or remote)

## Oracle schema
```sql
CREATE USER ECOM IDENTIFIED BY ecom_pwd
  DEFAULT TABLESPACE USERS
  TEMPORARY TABLESPACE TEMP
  QUOTA UNLIMITED ON USERS;

GRANT CONNECT, RESOURCE TO ECOM;
GRANT CREATE SESSION, CREATE TABLE, CREATE SEQUENCE, CREATE VIEW TO ECOM;
```

## Configure DB
Edit `src/main/resources/application.yml` with your Oracle connection details.

## Run
```bash
mvn spring-boot:run
```

Swagger UI:
- http://localhost:8080/swagger-ui/index.html
