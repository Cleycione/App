# PetMatch Backend

Spring Boot 3 (Java 21) backend for PetMatch, aligned to the provided front-end screens.

## Stack
- Java 21 (LTS)
- Spring Boot 3.4
- PostgreSQL
- Spring Session (JDBC)
- WebSocket (STOMP)
- Firebase Cloud Messaging (FCM)
- OpenAPI (Swagger UI)

## Run
1. Create database and user:
   - DB: `petmatch`
   - User: `petmatch`
   - Password: `petmatch`

2. Update `src/main/resources/application.yml` if needed.

3. Run:
```bash
mvn spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Auth notes
- Session-based auth (JSESSIONID cookie).
- Login and signup require CAPTCHA token (`app.captcha.secret`).
- `app.captcha.allow-bypass=true` is set for local dev; disable in production.

## WebSocket
- STOMP endpoint: `/ws`
- Topics:
  - Community: `/topic/community`
  - Direct room: `/topic/rooms/{roomId}`
- Send message: `/app/chat.send`

## FCM
Set the service account JSON path:
```
app:
  fcm:
    service-account-path: "C:/path/to/serviceAccount.json"
```

## API Overview
- Auth: `/api/auth/*`
- Posts (lost/found): `/api/posts`
- Map filters: query `lat`, `lng`, `radiusKm`
- Pets and health records: `/api/pets`
- Donations: `/api/donations`
- Caregivers: `/api/caregivers`
- Vets/Clinics: `/api/vets`
- Partners: `/api/partners`
- Chat: `/api/chat`
- Notifications: `/api/notifications`
- Accessibility settings: `/api/settings/accessibility`
- Patinhas: `/api/patinhas`
