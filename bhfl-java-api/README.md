# BFHL Java API

This is a REST API built with Java and Spring Boot for the Chitkara University coding challenge.

## Prerequisites

- Java 17 or later
- Maven 3.6 or later

## Configuration

1.  Open `src/main/resources/application.properties`.
2.  Update `official.email` with your actual email.
3.  Update `gemini.api.key` with your Google Gemini API key.

Alternatively, you can set environment variables:
- `OFFICIAL_EMAIL`
- `GEMINI_API_KEY`

## Running Locally

```bash
mvn spring-boot:run
```

## API Endpoints

### GET /health

Returns the API status and official email.

**Response:**
```json
{
    "is_success": true,
    "official_email": "YOUR_EMAIL"
}
```

### POST /bfhl

Handles various operations based on the input key.

**Supported Keys:**
- `fibonacci`: Returns Fibonacci series up to `n` terms.
- `prime`: Filters prime numbers from the input array.
- `lcm`: Calculates LCM of the input array.
- `hcf`: Calculates HCF (GCD) of the input array.
- `AI`: Asks a question to Google Gemini AI and returns a single-word response.

**Example Request:**
```json
{
    "fibonacci": 7
}
```

## Testing

Use the provided script to test all endpoints:

```bash
chmod +x test_api.sh
./test_api.sh
```

## Deployment

### Vercel
1.  Import the repository.
2.  Set Environment Variables (`OFFICIAL_EMAIL`, `GEMINI_API_KEY`).
3.  Deploy (Vercel automatic detection for Java might require custom config, usually standard jar deployment is better on Railway/Render).

### Railway / Render
1.  Connect your GitHub repository.
2.  Select `Dockerfile` or use Maven build provider.
3.  Command: `mvn clean package -DskipTests && java -jar target/bfhl-java-api-1.0.0.jar`.
4.  Set Environment Variables.
5.  Deploy.
