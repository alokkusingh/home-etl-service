# Agent Guide

## Scope
- This Spring Boot batch/ETL service imports bank statement PDFs or CSVs, processes transactions, persists data, and supports exports and Google Sheets workflows.
- The Maven compiler targets Java 25; the project uses generated protobuf/gRPC code for expense categorization.

## Development
- Build with `./mvnw clean package`; run relevant tests with `./mvnw test` and check `pom.xml` because test skipping is configured there.
- When changing `src/main/resources/proto/expenseCategorizer.proto`, follow the Java and gRPC generation steps in `README.md` and keep generated sources aligned.
- Treat statements, transactions, database connection details, and Google credentials as sensitive. Never add real financial data or secrets to fixtures, logs, or commits.
- Do not run import, refresh, or migration workflows against real files or services without explicit authorization.