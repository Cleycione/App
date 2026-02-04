# PetMatch Backend (Kotlin + Spring Boot)

Backend completo para o app PetMatch, alinhado às telas do frontend em React/TS.

## Stack
- Kotlin + Spring Boot 3
- PostgreSQL + PostGIS
- JPA/Hibernate (com Hibernate Spatial)
- Flyway
- JWT (access + refresh)
- Docker Compose
- OpenAPI/Swagger

## Como rodar

### Com Docker
```bash
docker compose up --build
```

### Local (Gradle instalado)
```bash
gradle bootRun
```

## Variáveis de ambiente
```
DB_HOST=localhost
DB_PORT=5432
DB_NAME=petmatch
DB_USER=petmatch
DB_PASS=petmatch
JWT_ISSUER=petmatch
JWT_ACCESS_TTL_MIN=30
JWT_REFRESH_TTL_DAYS=30
JWT_SECRET=uma-chave-com-no-minimo-32-caracteres
UPLOAD_DIR=uploads
```

## Swagger / OpenAPI
- Swagger UI: `/swagger-ui/index.html`
- OpenAPI JSON: `/v3/api-docs`

## Uploads
Os arquivos são salvos localmente em `UPLOAD_DIR` e expostos em `/uploads/**`.
Para S3 compatível, substitua `UploadService` por um client S3 e ajuste o `UploadController`.

## Autenticação
Header: `Authorization: Bearer <accessToken>`

## Endpoints principais (prefixo /api/v1)

### Auth
- `POST /auth/signup`
- `POST /auth/login`
- `POST /auth/refresh`

**Exemplo signup**
```json
{
  "name": "Ana",
  "address": "Rua A",
  "cpf": "12345678901",
  "profession": "Vet",
  "phone": "11999999999",
  "email": "ana@test.com",
  "password": "123456"
}
```

### Usuário
- `GET /users/me`
- `PATCH /users/me`
- `PATCH /users/me/preferences`
- `POST /users/me/trusted-devices`
- `DELETE /users/me/trusted-devices/{deviceId}`

### Posts (perdidos/encontrados)
- `POST /posts`
- `PATCH /posts/{id}`
- `GET /posts/{id}`
- `DELETE /posts/{id}`
- `GET /posts` (filtros: status, radiusKm, query, lat, lng)
- `POST /posts/{id}/updates?message=...`
- `GET /posts/{id}/timeline`
- `POST /posts/{id}/claims`
- `GET /posts/{id}/claims`
- `PATCH /posts/claims/{claimId}?status=PENDENTE|APROVADA|REJEITADA`

**Exemplo create post**
```json
{
  "status": "LOST",
  "photos": ["https://.../1.jpg"],
  "neighborhood": "Centro",
  "city": "São Paulo",
  "state": "SP",
  "latitude": -23.5,
  "longitude": -46.6,
  "occurredAt": "2026-02-02T10:00:00-03:00",
  "species": "CACHORRO",
  "size": "MEDIO",
  "color": "Marrom",
  "characteristics": "Orelhas grandes",
  "observations": "Muito dócil",
  "hasCollar": true,
  "injured": false,
  "injuryDetails": null,
  "contactAddress": "Rua B, 123",
  "contactPhone": "11999999999",
  "occurrenceType": "PERDI"
}
```

### Mapa
- `GET /map/posts` (status, radiusKm, lat, lng)

### Doações / Adoção
- `POST /donations`
- `PATCH /donations/{id}`
- `GET /donations/{id}`
- `DELETE /donations/{id}`
- `GET /donations` (species, size, ageRange, query, status, lat, lng, radiusKm)

### Pets + Carteira de Saúde
- `POST /pets`
- `PATCH /pets/{id}`
- `GET /pets`
- `GET /pets/{id}`
- `DELETE /pets/{id}`
- `PUT /pets/{id}/health-card`
- `GET /pets/{id}/health-card`

### Cuidadores / Vets / Parceiros
- `GET /caregivers`
- `GET /caregivers/{id}`
- `POST /caregivers/applications`
- `POST /caregivers/{id}/reviews`
- `GET /vets`
- `GET /vets/{id}`
- `POST /vets/applications`
- `POST /vets/{id}/reviews`
- `POST /clinics/applications`
- `GET /partners`
- `GET /partners/{id}`
- `POST /partners`
- `POST /partners/{id}/products`
- `PUT /partners/{id}/products/{productId}`
- `DELETE /partners/{id}/products/{productId}`
- `POST /partners/{id}/reviews`

### Chats
- `GET /chats`
- `GET /chats/{id}/messages`
- `POST /chats/{id}/messages`

### Patinhas
- `GET /wallet`
- `GET /wallet/transactions`
- `POST /wallet/transactions?type=EARN|REDEEM&description=...&amount=10`
- `POST /wallet/coupons`

### Comunidade + Menções
- `GET /community/messages`
- `POST /community/messages`
- `GET /community/mentions`
- `POST /community/mentions/{id}/read`
- `POST /community/mentions/read-all`

### Notificações
- `GET /notifications`
- `GET /notifications/unread-count`
- `POST /notifications/{id}/read`
- `POST /notifications/read-all`

### Upload
- `POST /uploads` (multipart `file`)

## Testes
```bash
gradle test
```

## Observações
- Geo-search usa PostGIS (`ST_DWithin`) e retorna `distanceKm`.
- Permissões básicas: apenas dono do recurso pode editar/apagar.
- Logs estruturados em JSON (Logstash encoder).
