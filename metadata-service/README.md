# Metadata Service (Spring Boot PoC)

## Overview
Spring Boot metadata service with support for AWS Secrets Manager to supply sensitive config (DB credentials). By default it runs with H2 for dev. Use the `AWS_SECRETS_NAME` env var to load secrets from Secrets Manager (JSON).

## Quick run (dev, H2)
mvn clean package
mvn spring-boot:run
# or
java -jar target/metadata-service-0.0.1-SNAPSHOT.jar

Service: http://localhost:8081
Health: http://localhost:8081/actuator/health

## API examples
Create:
curl -s -X POST http://localhost:8081/api/v1/videos -H "Content-Type: application/json" -d '{"title":"My Video","description":"desc"}' | jq

List:
curl http://localhost:8081/api/v1/videos | jq

Get:
curl http://localhost:8081/api/v1/videos/<id> | jq

Update status (simulate transcode callback):
curl -s -X POST http://localhost:8081/api/v1/videos/<id>/status -H "Content-Type: application/json" -d '{"status":"READY","manifestPath":"s3://.../master.m3u8"}' | jq

## Run with Postgres and Secrets Manager
1. Provision a Postgres DB (RDS) and a Secrets Manager secret that contains JSON with keys:
    - spring.datasource.url
    - spring.datasource.username
    - spring.datasource.password

Example secret JSON:
{
"spring.datasource.url": "jdbc:postgresql://<endpoint>:5432/metadata",
"spring.datasource.username": "dbadmin",
"spring.datasource.password": "SuperSecretPass"
}

2. Set env vars before starting:
   export AWS_REGION=ap-south-1
   export AWS_SECRETS_NAME="poc-netflix/db"   # or the secret ARN
# Optionally set SPRING_PROFILES_ACTIVE=docker if you use application-docker.yml
export SPRING_PROFILES_ACTIVE=docker

3. Run:
   mvn -DskipTests package
   java -jar target/metadata-service-0.0.1-SNAPSHOT.jar

The SecretsManagerInitializer will fetch the secret and inject properties into Spring Environment before DataSource is created.

## Local dev alternative (without Secrets Manager)
Set datasource env vars directly:
export SPRING_PROFILES_ACTIVE=docker
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/metadata
export SPRING_DATASOURCE_USERNAME=dev
export SPRING_DATASOURCE_PASSWORD=dev
java -jar target/metadata-service-0.0.1-SNAPSHOT.jar

## Notes
- AWS credentials for Secrets Manager are resolved via DefaultCredentialsProvider chain.
- For local testing with Secrets Manager use `aws configure` (profile) or set AWS_ACCESS_KEY_ID / AWS_SECRET_ACCESS_KEY env vars.
- Flyway runs at startup and applies migrations.
