# Course Management - ADO 4 (Spring Boot)

Projeto de exemplo para a ADO 4 — sistema de cadastro de cursos com:

- Spring Boot (Java)
- Thymeleaf (páginas web)
- Spring Data JPA (H2 in-memory)
- Spring Security (login admin)
- Validação com Bean Validation
- API REST com CRUD completo

## Como rodar

Requisitos:
- Java 17+
- Maven

No diretório do projeto, execute:

```bash
mvn spring-boot:run
```

A aplicação será iniciada em `http://localhost:8080`.

- Área pública: `http://localhost:8080/courses` (ou `/`)
- Área administrativa (web): `http://localhost:8080/admin/courses` (login)
- H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:coursedb`)

Usuário padrão:
- usuário: `admin`
- senha: `123`

API endpoints (necessário Basic Auth):
- `GET /api/courses`
- `GET /api/courses/{id}`
- `POST /api/courses`
- `PUT /api/courses/{id}`
- `DELETE /api/courses/{id}`

## Observações
- CSRF foi desabilitado para simplificar testes via API e formulários (educacional).
- Este projeto foi gerado automaticamente como base para a ADO — sinta-se à vontade para ajustar estilos ou adicionar recursos opcionais.


# Frontend improvements
- Added modern CSS and updated templates.
- Admin login redirects to /admin/courses after successful login.
