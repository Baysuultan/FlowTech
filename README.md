# FlowTech — каркас сайта про интеграцию ИИ в бизнес

Backend и frontend на Java (Spring Boot 3 + Thymeleaf + REST API).

## Что внутри

```
src/main/java/kz/flowai/
├── FlowAiApplication.java        # точка входа
├── controller/
│   ├── PageController.java       # отдаёт главную страницу
│   ├── LeadController.java       # REST: заявки с контактной формы
│   └── ChatController.java       # REST: AI-ассистент
├── service/
│   ├── LeadService.java          # in-memory хранилище заявок
│   └── AiChatService.java        # логика ответов ассистента + место для подключения реального LLM
├── model/                        # Lead, ChatMessage
├── dto/                          # запросы/ответы REST API с валидацией
└── config/
    └── GlobalExceptionHandler.java

src/main/resources/
├── templates/index.html          # разметка страницы (Thymeleaf)
├── static/css/style.css          # стили
└── static/js/main.js             # форма заявки + чат + анимация статистики
```

## Запуск

Нужны JDK 21+ и Maven.

```bash
mvn spring-boot:run
```

Сайт откроется на [http://localhost:8080](http://localhost:8080).

## REST API

### Заявки

```
POST /api/leads
Content-Type: application/json

{
  "name": "Иван",
  "phone": "+7 701 111-22-33",
  "company": "ТОО Ромашка",
  "message": "Хотим чат-бота для сайта"
}
```

`GET /api/leads` — список заявок (в реальном проекте закрывается авторизацией).

`PATCH /api/leads/{id}/status` — смена статуса, тело `{"status": "IN_PROGRESS"}`.

### AI-чат

```
POST /api/chat
Content-Type: application/json

{
  "message": "Сколько стоит внедрение?",
  "sessionId": null
}
```

Ответ содержит `reply` и `sessionId` — его нужно передавать в следующих запросах,
чтобы бэкенд удерживал контекст диалога.

## Куда развивать дальше

- Заменить `LeadService` на Spring Data JPA + Postgres.
- В `AiChatService.callExternalAiProvider(...)` подключить вызов реального LLM
  (например, Anthropic Messages API) вместо rule-based логики.
- Добавить Spring Security для защиты `GET /api/leads`.
- Разбить `index.html` на секции/фрагменты Thymeleaf по мере роста контента.
