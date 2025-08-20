# RestAssured API Automation Framework

This is a simple **API Automation Framework** built with:
- Java
- Maven
- TestNG
- RestAssured

## 🚀 Features
- Config-driven (base URL in `config.properties`)
- Supports **GET**, **POST form-data**, and **POST JSON**
- Example tests included

## 📂 Project Structure
```
src
 ├── main
 │   ├── java
 │   │   ├── base        # BaseTest setup
 │   │   ├── config      # ConfigManager
 │   │   └── utils       # ApiUtils (GET, POST utils)
 │   └── resources       # config.properties
 └── test
     └── java/tests      # Test classes
```

## ▶️ How to Run
1. Clone repo or unzip
2. Run tests with:
   ```bash
   mvn clean test
   ```

## 📌 Sample Tests
- `GetProductsTest` → Tests `/productsList`
- `FormDataTest` → Tests `/searchProduct`
- `JsonPayloadTest` → Example with JSON body


---

## 📊 Allure Reporting

This project is pre-configured with **Allure**.

### Run tests
```bash
mvn clean test
```

Allure results will be generated at: `target/allure-results`

### View the report (CLI)
1) Install Allure CLI (one time): https://docs.qameta.io/allure/#_get_started
2) Serve the report locally:
```bash
allure serve target/allure-results
```

### Or via Maven Plugin
```bash
mvn allure:report
# Open: target/site/allure-maven-plugin/index.html
```
