# TaskFlow API

> REST API de gerenciamento de projetos e tarefas construída com Java 21 e Spring Boot 4.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![JWT](https://img.shields.io/badge/Auth-JWT-yellow?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-green?style=flat-square)

---

## Sobre o Projeto

A **TaskFlow API** é uma API REST que permite gerenciar projetos e tarefas com controle de acesso por usuário. Cada usuário só acessa seus próprios recursos. A API conta com autenticação JWT, validação de dados, migrações de banco com Flyway e documentação interativa via Swagger.

---

## Tecnologias

| Tecnologia | Versão | Uso |
|-----------|--------|-----|
| Java | 21 | Linguagem |
| Spring Boot | 4.0.3 | Framework principal |
| Spring Security | 7.0.3 | Autenticação e autorização |
| Spring Data JPA | 4.0.3 | Persistência |
| Hibernate | 7.2.4 | ORM |
| MySQL | 8.0 | Banco de dados |
| Flyway | 11.14.1 | Migrations |
| JJWT | 0.12.6 | Geração e validação de JWT |
| MapStruct | 1.6.3 | Mapeamento de DTOs |
| Lombok | 1.18.42 | Redução de boilerplate |
| SpringDoc OpenAPI | 2.8.5 | Documentação Swagger |
| Docker Compose | — | Infraestrutura local |

---

## Arquitetura

```
src/main/java/br/leetjourney/taskflowapi/
├── config/
│   ├── CorsConfig.java
│   └── OpenApiConfig.java
├── controller/
│   ├── AuthController.java
│   ├── UserController.java
│   ├── ProjectController.java
│   └── TaskController.java
├── domain/
│   ├── entity/
│   │   ├── BaseEntity.java
│   │   ├── User.java
│   │   ├── Project.java
│   │   └── Task.java
│   └── enums/
│       ├── UserRole.java
│       ├── ProjectStatus.java
│       ├── TaskStatus.java
│       └── TaskPriority.java
├── dto/
│   ├── request/
│   └── response/
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── ErrorResponse.java
│   └── (exceções customizadas)
├── mapper/
│   ├── UserMapper.java
│   ├── ProjectMapper.java
│   └── TaskMapper.java
├── repository/
│   ├── UserRepository.java
│   ├── ProjectRepository.java
│   └── TaskRepository.java
├── security/
│   ├── JwtService.java
│   ├── JwtAuthenticationFilter.java
│   ├── SecurityConfig.java
│   └── SecurityUtils.java
└── service/
    ├── AuthService.java
    ├── UserService.java
    ├── ProjectService.java
    └── TaskService.java
```

### Fluxo de uma requisição

```
Cliente (Postman / Frontend)
         │
         ▼
JwtAuthenticationFilter       ← valida o token JWT
         │
         ▼
Controller                    ← recebe e valida o request
         │
         ▼
Service                       ← executa regras de negócio
         │
         ▼
Repository                    ← acessa o banco de dados
         │
         ▼
Resposta JSON padronizada
```

---

## Pré-requisitos

- Java 21+
- Maven 3.9+
- Docker e Docker Compose

---

## Configuração e execução

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/taskflow-api.git
cd taskflow-api
```

### 2. Configure as variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto:

```env
DB_PORT=3306
DB_NAME=taskflow_db
DB_USER=taskflow_user
DB_PASSWORD=taskflow_pass
JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
```

### 3. Suba o banco de dados

```bash
docker compose up -d
```

### 4. Execute a aplicação

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

---

## Banco de dados

As migrations são executadas automaticamente pelo Flyway na inicialização.

| Migration | Descrição |
|-----------|-----------|
| V1 | Criação da tabela `users` |
| V2 | Criação da tabela `projects` |
| V3 | Criação da tabela `tasks` |
| V4 | Dados de seed |
| V5 | Adição da coluna `updated_at` em `users` |

---

## Autenticação

A API usa **JWT Bearer Token**. Para acessar endpoints protegidos:

1. Registre um usuário em `POST /api/v1/auth/register`
2. Faça login em `POST /api/v1/auth/login`
3. Use o token retornado no header `Authorization: Bearer <token>`

Os tokens expiram em **24 horas**.

---

## Endpoints

### Auth

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| POST | `/api/v1/auth/register` | Registrar novo usuário | ❌ |
| POST | `/api/v1/auth/login` | Login e geração de token | ❌ |

### Users

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/v1/users/me` | Perfil do usuário autenticado | ✅ |
| PUT | `/api/v1/users/me` | Atualizar perfil | ✅ |

### Projects

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/v1/projects` | Listar projetos (paginado) | ✅ |
| POST | `/api/v1/projects` | Criar projeto | ✅ |
| GET | `/api/v1/projects/{id}` | Buscar projeto por ID | ✅ |
| PUT | `/api/v1/projects/{id}` | Atualizar projeto | ✅ |
| PATCH | `/api/v1/projects/{id}/status` | Atualizar status | ✅ |
| DELETE | `/api/v1/projects/{id}` | Deletar projeto | ✅ |

### Tasks

| Método | Endpoint | Descrição | Auth |
|--------|----------|-----------|------|
| GET | `/api/v1/projects/{projectId}/tasks` | Listar tarefas (paginado) | ✅ |
| POST | `/api/v1/projects/{projectId}/tasks` | Criar tarefa | ✅ |
| GET | `/api/v1/projects/{projectId}/tasks/{taskId}` | Buscar tarefa por ID | ✅ |
| PUT | `/api/v1/projects/{projectId}/tasks/{taskId}` | Atualizar tarefa | ✅ |
| PATCH | `/api/v1/projects/{projectId}/tasks/{taskId}/status` | Atualizar status | ✅ |
| DELETE | `/api/v1/projects/{projectId}/tasks/{taskId}` | Deletar tarefa | ✅ |

---

## Exemplos de uso

### Registrar usuário

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alexander",
    "email": "alexander@taskflow.com",
    "password": "senha123"
  }'
```

### Criar projeto

```bash
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Meu Projeto",
    "description": "Descrição do projeto"
  }'
```

### Criar tarefa

```bash
curl -X POST http://localhost:8080/api/v1/projects/1/tasks \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implementar autenticação",
    "description": "Configurar JWT",
    "priority": "HIGH",
    "dueDate": "2026-04-01"
  }'
```

---

## Regras de negócio

### Status de projetos

```
PLANNING → ACTIVE → COMPLETED
                  → ON_HOLD → ACTIVE
                            → CANCELLED
```

### Status de tarefas

```
TODO → IN_PROGRESS → DONE
                   → BLOCKED → IN_PROGRESS
```

### Isolamento por usuário

Cada usuário acessa apenas seus próprios projetos e tarefas. Tentativas de acessar recursos de outros usuários retornam `404 Not Found` — sem revelar que o recurso existe.

---

## Formato das respostas

### Sucesso

```json
{
  "success": true,
  "message": "Resource created successfully",
  "data": { },
  "timestamp": "2026-03-12T12:00:00"
}
```

### Erro de validação

```json
{
  "success": false,
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "path": "/api/v1/projects",
  "timestamp": "2026-03-12T12:00:00",
  "errors": [
    {
      "field": "name",
      "rejectedValue": null,
      "message": "Project name is required"
    }
  ]
}
```

### Erro de negócio

```json
{
  "success": false,
  "status": 422,
  "error": "Business Rule Violation",
  "message": "Invalid status transition: PLANNING → COMPLETED",
  "path": "/api/v1/projects/1/status",
  "timestamp": "2026-03-12T12:00:00"
}
```

---

## Documentação interativa

Com a aplicação rodando, acesse:

```
http://localhost:8080/swagger-ui.html
```

---

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.