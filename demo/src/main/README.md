# Author History

Small Spring Boot service that returns an author's profile description and article titles.

## Run

Java 17 or newer and Maven are required.

```powershell
cd demo
mvn spring-boot:run
```

Open:

http://localhost:8080/authorHistory?authorName=epaga

## Build

```powershell
cd demo
mvn clean test
```

The `/authorHistory` endpoint calls the HackerRank JSON mock API for author details and articles.

