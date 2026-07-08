# End-to-End Test Automation Framework

A hybrid test automation framework combining **UI** (Selenium WebDriver) and **REST API** (REST Assured) testing for e-commerce applications. Built with Java, TestNG, and Maven, following the **Page Object Model (POM)** design pattern.

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 11+ | Programming language |
| Selenium WebDriver 4.15 | Browser automation |
| TestNG 7.8 | Test runner & orchestration |
| REST Assured 5.3 | REST API testing |
| Maven | Build & dependency management |
| ExtentReports 5.1 | HTML reporting |
| Log4j2 | Logging |
| WebDriverManager | Automated driver management |
| Apache POI | Excel data-driven testing |
| Gson / Jackson | JSON serialization |

## Project Structure

```
src/
├── main/java/
│   ├── api/              # REST API endpoint classes
│   │   ├── UserApi.java
│   │   ├── ProductApi.java
│   │   ├── CartApi.java
│   │   └── OrderApi.java
│   ├── pages/            # Page Object Model (SauceDemo)
│   │   ├── BasePage.java         # Common page actions
│   │   ├── LoginPage.java
│   │   ├── HomePage.java
│   │   ├── ProductPage.java
│   │   ├── CartPage.java
│   │   ├── CheckoutPage.java
│   │   └── OrderConfirmationPage.java
│   ├── pojo/             # Java beans for request/response models
│   │   ├── User.java
│   │   ├── Product.java
│   │   ├── Cart.java
│   │   ├── CartItem.java
│   │   └── Order.java
│   ├── utils/            # Reusable utilities
│   │   ├── ConfigReader.java     # Properties file reader
│   │   ├── DriverManager.java    # Thread-safe WebDriver manager
│   │   ├── APIUtils.java         # REST Assured base setup
│   │   ├── ExcelUtils.java       # Excel data reader
│   │   ├── LogUtils.java         # Log4j2 wrapper
│   │   └── WaitUtils.java        # Explicit wait helpers
│   └── listeners/        # TestNG listeners
│       ├── TestListener.java          # ExtentReports + screenshot on failure
│       ├── RetryAnalyzer.java         # Auto-retry failed tests (max 2)
│       └── AnnotationTransformer.java # Global retry attachment
└── test/java/
    ├── base/             # Base test classes
    │   ├── BaseTest.java          # UI tests (driver lifecycle)
    │   └── BaseAPITest.java       # API-only tests (no browser)
    ├── tests/
    │   ├── E2E_FlowTest.java      # End-to-end: UI login → add/remove cart → checkout → API verify
    │   ├── api/
    │   │   ├── UserAPITest.java       # 6 tests
    │   │   ├── ProductAPITest.java    # 6 tests
    │   │   ├── CartAPITest.java       # 7 tests
    │   │   └── OrderAPITest.java      # 5 tests
    │   └── ui/
    │       ├── LoginUITest.java       # 6 tests (valid, invalid, locked out, logout)
    │       └── CartUITest.java        # 5 tests (add, remove, multiple items, continue shopping)
    └── dataproviders/
        └── TestDataProvider.java  # 7 @DataProvider methods
```

## Test Coverage

### UI Tests (SauceDemo)
- Login with valid credentials
- Login with invalid credentials / empty fields / locked out user
- Logout
- Add single & multiple products to cart
- Remove products from cart
- Cart page verification
- Continue shopping navigation

### API Tests (FakeStoreAPI)
- **Users**: CRUD operations + login authentication
- **Products**: CRUD operations + response structure validation
- **Carts**: CRUD, filter by user, empty cart
- **Orders**: Create, fetch by ID/user, response validation

### End-to-End Flow
Login (UI) → Browse catalog → Add products (UI) → Remove products (UI) → Checkout (UI) → Confirm order (UI) → Verify API data consistency

## Prerequisites

- Java 11 or higher
- Maven 3.8+
- A browser (Chrome or Firefox) for UI tests

## Setup

```bash
# Clone the repository
git clone https://github.com/Yashshree-07/End-to-End-Test-Automation-Framework-using-Selenium-WebDriver-Java-TestNG-and-REST-API-Testing.git

# Navigate to project
cd restapi

# Install dependencies
mvn clean compile
```

## Running Tests

```bash
# Run full suite (UI + API)
mvn clean test

# Run API-only tests (no browser required)
mvn test -DsuiteXmlFile=testng-api.xml

# Run UI-only tests
mvn test -DsuiteXmlFile=testng-ui.xml

# Run specific test class
mvn test -Dtest=LoginUITest
```

## Configuration

Edit `src/test/resources/config.properties`:

```properties
# Browser: chrome or firefox
browser=chrome
headless=false

# Application URLs
app.url=https://www.saucedemo.com
api.base.uri=https://fakestoreapi.com

# Timeouts (seconds)
implicit.wait=10
explicit.wait=15
page.load.timeout=30

# Credentials
app.username=standard_user
app.password=secret_sauce
```

## Reports & Logs

| Artifact | Location |
|----------|----------|
| ExtentReports (HTML) | `test-output/ExtentReport.html` |
| Logs | `logs/app.log` |
| Failure screenshots | Embedded in ExtentReport (base64) |

## Features

- **Page Object Model** — Maintainable, reusable page classes
- **Thread-safe WebDriver** — `ThreadLocal<WebDriver>` enables parallel execution
- **Hybrid testing** — UI + API verification in a single test flow
- **Data-driven testing** — Excel-based test data via Apache POI
- **Automatic retries** — Failed tests retry up to 2 times
- **Comprehensive reporting** — Dark-themed ExtentReports with screenshots on failure
- **Structured logging** — Log4j2 with console + file appenders
- **Configurable** — All settings externalized in `config.properties`
