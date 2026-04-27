# Web Scraping System

## Overview
This project is a Java-based web application built with **Spring Boot**. It combines **Web Scraping** capabilities using **Selenium**. The application is designed to automatically collect movie data from IMDb.

---

## Technical Stack
- **Language**: Java 11
- **Framework**: Spring Boot 2.7.13
- **Build Tool**: Maven
- **Database**: Microsoft SQL Server (MSSQL)
- **ORM**: Spring Data JPA (Hibernate)
- **Web Scraping**: Selenium WebDriver (Chrome)
- **Utilities**: Lombok, Guava
- **Testing**: JUnit 4

---

## Core Features

### 1. Web Scraping (IMDb Top 100)
The application features a `ScrapingService` that uses Selenium to automate a Chrome browser and scrape data from IMDb.
- **Target URL**: `https://www.imdb.com/chart/top/`
- **Mechanism**: Triggered automatically on startup using `@PostConstruct`.
- **Data Collected**:
  - Movie Title
  - Release Year
  - Star Rating
  - Duration
  - Guidance Rating (e.g., PG-13, R)
- **Storage**: Scraped data is mapped to the `MovieModel` and saved in the `First_100_Movie` table.

## Project Structure
```text
CRUD/
├── src/main/java/com/example/demo/
│   ├── controller/         # REST API Controllers
│   │   └── ScrapingController.java
│   ├── model/              # JPA Entities (Database Tables)
│   │   ├── MovieModel.java
│   ├── repository/         # Data Access Layer (JPA Repositories)
│   │   ├── MovieRepository.java
│   ├── service/            # Business Logic Layer
│   │   └── ScrapingService.java
│   └── utility/            # Scraping Logic & Configuration
│       ├── ScrapingConfiguration.java
├── pom.xml                 # Maven dependencies
└── HELP.md                 # Project help documentation
```

---

## Key Components Analysis

### Scraping Logic (`ScrapingService.java`)
The scraping logic is quite specific, using XPaths and CSS selectors to target IMDb's layout. It handles the list of elements and iterates through the top 100 movies.
> **Note**: Selenium requires a `ChromeDriver` bean, which is likely configured in `ScrapingConfiguration.java`.

### Data Persistence
The project uses `spring-boot-starter-data-jpa` which simplifies database interactions. Repositories extend `JpaRepository`, providing out-of-the-box methods for database operations.

### Configuration
- **Database**: The application connects to an MSSQL server. It uses Hibernate's `update` mode for schema management.
- **Selenium Driver**: The Chrome WebDriver path is currently hardcoded in `ScrapingConfiguration.java` to a local directory (`C:\Users\zakaria.sarker\...`).

---

## Potential Improvements
1. **Configurable Driver Path**: Move the `webdriver.chrome.driver` path to `application.properties` to make the project portable across different environments.
2. **Error Handling**: Enhance scraping logic to handle network timeouts or changes in IMDb's website structure.
3. **Asynchronous Scraping**: Instead of using `@PostConstruct` (which blocks startup), move scraping to a background task or a scheduled job (`@Scheduled`).
4. **Validation**: Add Bean Validation (`@Valid`) to the Student API to ensure data integrity.
5. **Headless Mode**: Configure Selenium to run in headless mode (`options.addArguments("--headless")`) for server-side execution without a UI.

---