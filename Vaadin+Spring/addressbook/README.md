Addressbook Tutorial
====================

Przykładowa aplikacja Vaadin Flow 24 z Spring Boot 3 i Spring Framework 6.

Domyślnie aplikacja używa bazy H2 w pamięci. Własną bazę PostgreSQL można ustawić
przez właściwości Spring:

```properties
spring.datasource.url=jdbc:postgresql://localhost/addressbook
spring.datasource.username=addressbook
spring.datasource.password=addressbook
spring.datasource.driver-class-name=org.postgresql.Driver
```

Uruchomienie
------------

```bash
mvn spring-boot:run
```

Aplikacja będzie dostępna pod adresem `http://localhost:8080/`.
