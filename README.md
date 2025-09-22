# Mental Health Support Demo Application

## Summary
This is a Spring Boot application that provides a mental health support platform with chat functionality, assessments (PHQ-9), and user management. It showcases Spring Boot's core features including web services, WebSocket for real-time chat, JPA for data persistence, security, and internationalization.

## Structure
- **src/main/java**: Contains the application source code
  - `com.example.demo`: Main package
    - `domain`: JPA entities (Assessment, Conversation, UserAccount)
    - `repo`: JPA repositories
    - `service`: Business logic (AI chat service, triage service)
    - `web`: Controllers (REST and web)
    - `websocket`: WebSocket configuration and handlers
    - `config`: Security and other configurations
    - `crypto`: Encryption utilities
- **src/main/resources**: Contains application configuration files
  - `templates`: Thymeleaf HTML templates (chat.html, phq9.html, login.html)
  - `static`: Static assets
  - `messages.properties`: Internationalization messages (English, Spanish, French)
  - `application.properties`: Spring configuration
- **src/test**: Contains test classes
- **.mvn**: Maven wrapper files
- **pom.xml**: Maven project configuration

## Language & Runtime
**Language**: Java  
**Version**: Java 21  
**Build System**: Maven  
**Package Manager**: Maven  
**Framework**: Spring Boot 3.5.6  

## Dependencies
**Main Dependencies**:
- spring-boot-starter-data-jpa: JPA data access
- spring-boot-starter-web: Web application support
- spring-boot-starter-security: Authentication and authorization
- spring-boot-starter-websocket: WebSocket support for chat
- spring-boot-starter-validation: Input validation
- spring-boot-starter-thymeleaf: Template engine
- spring-boot-starter-actuator: Application monitoring
- h2: In-memory database (runtime scope)
- springdoc-openapi-starter-webmvc-ui: API documentation
- google-genai: Google Generative AI for chat responses

**Development Dependencies**:
- spring-boot-starter-test: Testing framework

## Features
- User authentication and session management
- Real-time chat with AI support using Google Gemini
- PHQ-9 depression assessment with automatic scoring and triage
- Internationalization (English, Spanish, French)
- WebSocket-based messaging
- RESTful API for assessments
- H2 database console for development

## Build & Installation
```bash
# Build the project
./mvnw clean install

# Run the application
./mvnw spring-boot:run

# Create an OCI image (Docker)
./mvnw spring-boot:build-image
```

## Main Files & Resources
**Application Entry Point**: src/main/java/com/example/demo/DemoApplication.java  
**Configuration**: src/main/resources/application.properties  

## Testing
**Framework**: JUnit 5 with Spring Boot Test  
**Test Location**: src/test/java/com/example/demo  
**Naming Convention**: *Tests.java  
**Run Command**:
```bash
./mvnw test
```

## API Endpoints
- GET /chat: Chat interface
- GET /assessments/phq9: PHQ-9 assessment form
- POST /api/assessments/phq9: Submit PHQ-9 assessment
- POST /api/conversations/start: Start a new conversation
- WebSocket: /ws-chat for real-time messaging

## Database
Uses H2 in-memory database for development. Access console at /h2-console when running.

## Security
Basic authentication with in-memory users (configured in SecurityConfig). Uses BCrypt for password encoding.

## AI Integration
Integrates with Google Gemini API for generating supportive chat responses. Requires GEMINI_API_KEY environment variable.