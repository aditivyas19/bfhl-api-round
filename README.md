# BFHL API Round

Spring Boot REST API for the BFHL API Round submission.

Candidate details:

- Name: Aditi Vyas
- DOB: 25/01/2005
- Roll Number: 0827IT231010
- Email: aditivyas231009@acropolis.in
- GitHub: aditivyas19

## Tech Stack

- Java 17
- Spring Boot
- Maven
- JUnit 5

## API Endpoints

### POST /bfhl

Processes an input array and returns numbers, alphabets, special characters, sum, and the required concatenated string.

Sample request:

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

Sample response:

```json
{
  "is_success": true,
  "user_id": "aditi_vyas_25012005",
  "email": "aditivyas231009@acropolis.in",
  "roll_number": "0827IT231010",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

### GET /health

Health check endpoint.

Sample response:

```json
{
  "status": "UP"
}
```

## How To Run Locally

```bash
mvn spring-boot:run
```

The API will start at:

```text
http://localhost:8080
```

## Build JAR

```bash
mvn clean install
```

Generated JAR:

```text
target/bfhl-api-round-0.0.1-SNAPSHOT.jar
```

Run the JAR:

```bash
java -jar target/bfhl-api-round-0.0.1-SNAPSHOT.jar
```

## Run Tests

```bash
mvn test
```

## Postman Testing

1. Create a new `POST` request.
2. URL for local testing:

```text
http://localhost:8080/bfhl
```

3. Go to `Body` -> `raw` -> select `JSON`.
4. Add this body:

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

5. Send the request and check the JSON response.
6. For health check, create a `GET` request:

```text
http://localhost:8080/health
```

## Render Deployment

This project is ready for Render as a Web Service.

Recommended Render setup:

- Hosting platform: Render
- Service type: Web Service
- Repository: `https://github.com/aditivyas19/bfhl-api-round`
- Runtime: Docker
- Dockerfile path: `./Dockerfile`
- Health check path: `/health`

If Render asks for manual Java commands, use:

```text
Build command: mvn clean install
Start command: java -jar target/bfhl-api-round-0.0.1-SNAPSHOT.jar
```

The included `render.yaml` can also be used as a Render Blueprint.

After deployment, your API URLs will look like this:

```text
POST /bfhl API URL:
https://your-render-url.onrender.com/bfhl

GET /health API URL:
https://your-render-url.onrender.com/health
```

## Submission Details

```text
POST /bfhl API URL:
https://your-render-url.onrender.com/bfhl

GET /health API URL:
https://your-render-url.onrender.com/health

GitHub Repository:
https://github.com/aditivyas19/bfhl-api-round

Hosting Platform Used:
Render
```
