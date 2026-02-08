# Golden Raspberry Awards API

Apresenta um API RESTful para consulta de indicados e vencedores da categoria Pior Filme do Golden Raspberry Awards.

## Requisitos

- **Java 21** ou superior
- **Maven 3.9+**

## Como executar

```bash
mvn spring-boot:run
```

Contexto Web `http://localhost:8080/raspberry`.

## Testes de integração

```bash
mvn clean test
```

## Endpoint

### Intervalos de prêmios entre produtores

```
GET /raspberry/api/awards/producers/intervals
```

Retorna o(s) produtor(es) com maior intervalo entre dois prêmios consecutivos e o(s) que obteve(ram) dois prêmios mais rápido.

## API

Com a aplicação em execução:

- **Swagger UI:** `http://localhost:8080/raspberry/swagger-ui.html`

## Console H2

`http://localhost:8080/raspberry/h2-console` com as credenciais:

- **JDBC URL:** `jdbc:h2:mem:razziesdb`
- **User:** `sa`
- **Password:** *(não há senha)*

## SDK, Bibliotecas e Dependências

- Java 21
- Spring Boot 3.4.2
- Spring Data JPA
- H2 Database
- Lombok
- OpenCSV
- SpringDoc OpenAPI