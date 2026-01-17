# Leadicon Rule Engine – Spring Boot

## Objective
Build a Spring Boot based Rule Engine API that evaluates transactions against dynamically configurable rules.

## Features
- Dynamic rule evaluation using ScriptEngine
- In-memory rule storage (no DB)
- Clean REST API design

## APIs

### POST /rules
Stores rules dynamically.

### GET /rules
Returns active rules.

### POST /evaluate
Evaluates transactions and returns matching ones.

## Example Rule
```
amount > 1000 && type == 'credit'
```

## How to Run
```
mvn spring-boot:run
```

## Tech Stack
- Java
- Spring Boot
- ScriptEngineManager