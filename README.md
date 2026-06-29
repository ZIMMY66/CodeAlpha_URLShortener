# CodeAlpha Task 1 — URL Shortener 🔗

A Spring Boot REST API that shortens long URLs into short, shareable links.

## Tech Stack
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 In-Memory Database
- Lombok

## How to Run

### Prerequisites
- Java 17 installed
- Maven installed

### Steps
```bash
# 1. Clone / navigate to project folder
cd url-shortener

# 2. Run the project
mvn spring-boot:run

# 3. Server starts at http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Welcome message |
| POST | `/shorten` | Create a short URL |
| GET | `/s/{shortCode}` | Redirect to original URL |
| GET | `/stats/{shortCode}` | Get click statistics |
| GET | `/urls` | Get all shortened URLs |
| DELETE | `/urls/{shortCode}` | Delete a short URL |

## Example Usage (using Postman or curl)

### Shorten a URL
```
POST http://localhost:8080/shorten
Content-Type: application/json

{
  "url": "https://www.google.com/search?q=spring+boot+tutorial"
}
```

Response:
```json
{
  "originalUrl": "https://www.google.com/search?q=spring+boot+tutorial",
  "shortUrl": "http://localhost:8080/s/abc123",
  "message": "Short URL created successfully!"
}
```

### Redirect
```
GET http://localhost:8080/s/abc123
→ Redirects to original URL
```

### Get Stats
```
GET http://localhost:8080/stats/abc123
```

## H2 Database Console
Open browser: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:urldb`
- Username: `sa`
- Password: (leave empty)

---
Made with ❤️ for CodeAlpha Internship
