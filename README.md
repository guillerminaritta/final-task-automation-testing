📄 README.md — Automated Testing Project (SauceDemo)
🚀 Final Task – Automated Testing (Java + Selenium + TestNG)

This project implements the required automated tests for the login functionality of:

👉 https://www.saucedemo.com/

The solution uses Selenium WebDriver, TestNG, Maven, AssertJ, SLF4J logging, and supports parallel execution in Chrome and Firefox, following a Page Object Model (POM) architecture.

✅ Implemented Use Cases
UC-1 — Login with empty credentials

Enter any username and password

Clear both fields

Click the Login button

Validate the error message:
"Epic sadface: Username is required"

UC-2 — Login without password

Enter any username and password

Clear only the password field

Click the Login button

Validate the error message:
"Epic sadface: Password is required"

UC-3 — Valid login

Use an accepted username (e.g., standard_user)

Enter password: secret_sauce

Click Login

Validate that the next page displays the text:
"Swag Labs"

🧪 How to Run the Tests
▶ Run all tests (Chrome + Firefox in parallel)

From the project root:

mvn clean test


TestNG automatically uses testng.xml, which launches Chrome and Firefox in parallel and executes all use cases in both browsers.

▶ Run from IntelliJ

Right-click:

src/test/resources/testng.xml → Run

📂 Project Structure

This project follows the Page Object Model (POM) design pattern.

final-task/
├─ README.md
├─ pom.xml
└─ src
└─ test
├─ java
│   └─ com.epam.training.guillermina_ritta
│       ├─ base
│       │   └─ BaseTest.java
│       ├─ driver
│       │   └─ DriverFactory.java
│       ├─ page
│       │   ├─ LoginPage.java
│       │   └─ InventoryPage.java
│       └─ tests
│           └─ LoginTests.java
└─ resources
└─ testng.xml

🧱 Component Breakdown
🔹 DriverFactory (Singleton + ThreadLocal)

Manages WebDriver creation for Chrome and Firefox

Implements the Singleton pattern

Uses ThreadLocal to isolate a WebDriver per thread

Ensures safe parallel execution

🔹 BaseTest (Test Lifecycle Management)

@BeforeMethod → initializes WebDriver

@AfterMethod → quits WebDriver

Provides driver and log to all test classes

Serves as a template for consistency across tests

🔹 LoginPage (Page Object)

Contains all CSS locators for the login form

Offers methods for typing, clearing inputs, clicking login, and retrieving error messages

🔹 InventoryPage (Page Object)

Represents the dashboard page after a successful login

Provides a single method to retrieve the title “Swag Labs”

🔹 LoginTests

Contains UC-1, UC-2, and UC-3

Uses TestNG DataProviders for parametrization

Uses AssertJ for readable assertions

Interacts only through Page Objects

Includes logging for every step

🔹 testng.xml

Defines the test suite

Runs Chrome and Firefox in parallel using:

parallel="tests" thread-count="2"


Injects the browser parameter into BaseTest

⚙️ Technologies Used
Technology	Purpose
Java 11+	Main programming language
Maven	Dependency & project management
Selenium WebDriver	Browser automation
TestNG	Test runner + DataProviders
AssertJ	Fluent assertions
SLF4J + simple logger	Logging system
WebDriverManager	Automatic driver resolution
Chrome & Firefox	Supported browsers
Page Object Model (POM)	Test architecture
Singleton + ThreadLocal	WebDriver management
Parallel execution	Multi-threaded testing