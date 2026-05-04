# Tech Challenge Fase 1 — Sistema de gestão de restaurantes

Backend desenvolvido com Spring Boot para gerenciamento de usuários de um sistema de restaurantes compartilhado.

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- PostgreSQL 16
- Docker + Docker Compose
- Swagger/OpenAPI (springdoc)

## Como executar

### Pré-requisitos
- Docker Desktop instalado e em execução

### Subir tudo com Docker
```bash
docker-compose up --build
```

### Ou rodar local (só o banco no Docker)
```bash
docker-compose up -d postgres
./mvnw spring-boot:run
```

## Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | /api/v1/usuarios | Cadastrar usuário |
| GET | /api/v1/usuarios?nome= | Buscar por nome |
| PUT | /api/v1/usuarios/{id} | Atualizar dados |
| PATCH | /api/v1/usuarios/{id}/senha | Trocar senha |
| DELETE | /api/v1/usuarios/{id} | Excluir usuário |
| POST | /api/v1/auth/login | Validar login |

## Documentação

Swagger disponível em: http://localhost:8080/swagger-ui/index.html

## Coleção Postman

O arquivo `collection.json` na raiz do projeto contém todos os cenários de teste.
