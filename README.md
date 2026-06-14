# Weather SFTP

Spring Boot application that:

1. Reads city names from files stored on an SFTP server.
2. Fetches latitude and longitude using Open-Meteo Geocoding API.
3. Retrieves current weather data from Open-Meteo Weather API.
4. Stores weather information in PostgreSQL.
5. Supports scheduled weather data collection.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker Compose
- SFTP Server
- Open-Meteo API

## Project Structure

- config/
- controller/
- dto/
- entity/
- repository/
- scheduler/
- service/

## Run

```bash
docker-compose up -d
./mvnw spring-boot:run
