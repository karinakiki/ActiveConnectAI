# ActiveConnect AI – Backend

Backend for ActiveConnect, an events app with an AI assistant called **Nimiris**. You describe an event in plain language, and the assistant works out the details, looks up users and sends emails through tool calls to a local LLM.

> **Status:** in development. See [Current status](#current-status) for what works today.

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.2.1 (Web MVC, Data JPA, Security, Mail, WebSocket) |
| AI | Spring AI 2.1.1 with Ollama (`gemma4:12b`) |
| Chat history | Spring AI Session, stored through JDBC |
| Database | MySQL |
| Build | Maven (wrapper included) |

## Getting started

### Requirements

- JDK 25
- MySQL on `localhost:3306`
- [Ollama](https://ollama.com) on `localhost:11434`
- A Gmail account with an app password, for sending emails

### 1. Pull the model

```bash
ollama pull gemma4:12b
```

### 2. Set the passwords

Spring Boot reads these environment variables, and they override the values in `application.properties`. Never commit real passwords.

| Variable | Purpose |
|---|---|
| `SPRING_DATASOURCE_USERNAME` | MySQL user |
| `SPRING_DATASOURCE_PASSWORD` | MySQL password |
| `SPRING_MAIL_USERNAME` | Gmail address used as the sender |
| `SPRING_MAIL_PASSWORD` | Gmail app password |

PowerShell:

```powershell
$env:SPRING_DATASOURCE_PASSWORD = "your-mysql-password"
$env:SPRING_MAIL_PASSWORD = "your-gmail-app-password"
```

In IntelliJ, set them under **Run > Edit Configurations > Environment variables**.

### 3. Run

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

The API runs on `http://localhost:8080`. The `activeConnectAI` database and its tables are created on first start.

## Configuration

Main settings in `src/main/resources/application.properties`:

| Property | Value | Meaning |
|---|---|---|
| `spring.ai.ollama.chat.model` | `gemma4:12b` | Model used by the assistant |
| `spring.ai.ollama.chat.num-ctx` | `8192` | Context size, shared by prompt, tools, history and answer |
| `spring.ai.ollama.chat.think` | `false` | Turns off the model's reasoning output |
| `spring.jpa.hibernate.ddl-auto` | `update` | Updates the tables from the entities |

## API

| Method | Path | Body | Status |
|---|---|---|---|
| POST | `/public/api/ollama/eventCreateRequest` | `{ "prompt": "..." }` | Working, returns the assistant's reply as text |
| POST | `/public/api/ollama/ask-ai` | `{ "prompt": "..." }` | Placeholder |
| POST | `/public/sendMailCode` | `{ "to": "..." }` | Sends a verification code |
| POST | `/public/sendMail` | `EmailDetails` | Placeholder |
| POST | `/api/register` | `RegisterUserDTO` | Placeholder |
| POST | `/api/login` | `LoginUserDTO` | Placeholder |
| POST | `/api/log-out` | user name | Placeholder |

Paths under `/public/**` need no login. Everything else does.

Example:

```bash
curl -X POST http://localhost:8080/public/api/ollama/eventCreateRequest \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Create an event called Autumn Hackathon Kickoff in Timisoara for 85 people. My name is Nicu."}'
```

The current code looks up a user named `Nicu` on every request, so that row must exist in the `users` table:

```sql
INSERT INTO users (name, forename) VALUES ('Nicu', 'YourForename');
```

## AI tools

Defined in `utils/SpringAiTools.java`:

| Tool | Purpose | Status |
|---|---|---|
| `getCurrentDateTime` | Returns the current date and time | Working |
| `getUserDetails` | Finds a user by exact name | Working |
| `sendMail` | Sends an email | Sends, but doesn't report the result to the model |
| `createEvent` | Creates an event | Not saved to the database yet |
| `setAlarm` | Sets an alarm | Placeholder, only logs the time |

## Project structure

```text
src/main/java/com/connect/active
├── config        CORS, security and email details
├── controller    REST endpoints
├── dto           Request objects
├── entities      Event, User, EmailTemplate
├── repo          Spring Data repositories
├── service
│   ├── interface_        Service interfaces
│   └── implementation    Service implementations
└── utils         AI tools, system prompt, AI response, helpers

src/main/resources
├── application.properties
├── application-dev.properties
└── email-templates.json
```

## Current status

**Working**
- Prompts to the local model, with tool calling and stored chat history
- User lookup by name
- Emails with templates and verification codes

**To do**
- [ ] Save events in `createEvent`, with the real creator
- [ ] Use a separate conversation ID per user and chat (currently fixed)
- [ ] Return the email result to the model
- [ ] Implement registration, login and logout, and store email and password hash in `User`
- [ ] Require login for the AI and email endpoints
- [ ] Add the missing `event_invite` email template
- [ ] Add tests
