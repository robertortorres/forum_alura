# Fórum Hub - API REST (Spring Boot + JWT)

Projeto completo do **Desafio Fórum Hub** (Oracle Next Education / Alura).  
Implementa CRUD de tópicos com autenticação e autorização via **JWT (Bearer Token)**, seguindo boas práticas.

## ✅ Requisitos atendidos
- CRUD de tópicos: listar, detalhar, criar, atualizar e deletar
- Relacionamentos: **Tópico** pertence a **Usuário (autor)** e a **Curso**
- Segurança: **Spring Security + JWT** (stateless)
- Autorização: **somente o autor** pode atualizar/deletar seu próprio tópico
- Validações com Bean Validation
- Tratamento de erro 404 (EntityNotFoundException)
- Documentação Swagger UI (SpringDoc)
- Testes automatizados (JUnit + MockMvc)

---

## 🧰 Tecnologias
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (JJWT)
- H2 Database
- SpringDoc OpenAPI (Swagger UI)
- JUnit 5 / MockMvc

---

## ▶️ Como rodar (dev)
```bash
mvn spring-boot:run
```

- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console  
  JDBC URL: `jdbc:h2:mem:forumhub` (usuário `sa`, senha vazia)

> O projeto já sobe com dados iniciais (usuários e cursos) via `data.sql`.

---

## 🔐 Usuários de exemplo
Senha para todos: `123456`

- `alice@forum.com`
- `bob@forum.com`

---

## 🔑 Login e token JWT
**POST** `/login`

Exemplo (curl):
```bash
curl -X POST http://localhost:8080/login       -H "Content-Type: application/json"       -d '{"email":"alice@forum.com","senha":"123456"}'
```

Resposta:
```json
{ "token": "eyJhbGciOi..." }
```

Use o token nas rotas protegidas:
```
Authorization: Bearer <token>
```

---

## 📌 Endpoints principais

### Listar tópicos (público)
**GET** `/topicos`

### Detalhar tópico (público)
**GET** `/topicos/{id}`

### Criar tópico (autenticado)
**POST** `/topicos`
```json
{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como funciona o FilterChain?",
  "curso": "Java"
}
```

### Atualizar tópico (somente autor)
**PUT** `/topicos/{id}`
```json
{
  "titulo": "Dúvida resolvida",
  "mensagem": "Entendi o FilterChain :)"
}
```

### Deletar tópico (somente autor)
**DELETE** `/topicos/{id}`

---

## 🧪 Testes automatizados
```bash
mvn test
```

Os testes cobrem:
- 401 quando não há token
- 201/200 em cenários válidos
- 403 quando usuário tenta alterar tópico de outra pessoa

---

## 📁 Estrutura (visão rápida)
- `controller/` endpoints REST
- `domain/` entidades JPA
- `domain/dto/` DTOs de entrada/saída
- `repository/` repositórios
- `security/` JWT + Spring Security
- `service/` regras de negócio (inclusive autorização por autor)

---

## 📝 Observações
- Em produção, troque `api.security.token.secret` por uma variável de ambiente.
- Ajuste CORS se for consumir via front-end.

Boa entrega 🚀
