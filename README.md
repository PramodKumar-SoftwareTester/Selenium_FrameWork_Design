# Selenium Framework Design

An end-to-end test automation framework built with **Selenium WebDriver**, **TestNG**, **Cucumber (BDD)**, and the **Page Object Model (POM)** to automate an E-Commerce website.

## Key Features
* **Page Object Model (POM):** Separates page locators and actions from test logic for easier maintenance and reusability.
* **Hybrid Execution Support:** Run automated tests using either **TestNG** XML suites or **Cucumber (BDD)** feature files.
* **Data-Driven Testing:** Supports parameterized test execution to validate multiple scenarios cleanly.
* **Reusable Utilities:** Centralized helper methods for waits, browser setup, and common WebDriver actions.
* **HTML Reporting:** Automatically generates detailed execution reports inside the `Reports/` folder after each test run.
* **Maven Integration:** Manages dependencies and enables straightforward command-line execution.

## Tech Stack
* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **BDD Framework:** Cucumber (Gherkin feature files)
* **Build & Dependency Management:** Maven (`pom.xml`)
* **Design Pattern:** Page Object Model (POM)
* **Reporting:** HTML Test Reports (`Reports/`)

## Project Structure
```text
Selenium_FrameWork_Design/
├── src/                # Page objects, test classes, utilities, step definitions & feature files
├── testSuites/         # TestNG XML suite files for test execution
├── Reports/            # Generated HTML execution reports
├── pom.xml             # Maven dependencies and build plugins
└── .gitignore          # Ignored files and build artifacts
```

## Prerequisites
* **Java JDK** (8 or higher)
* **Maven** (installed and added to system `PATH`)
* An IDE such as **IntelliJ IDEA** or **Eclipse**
* Supported browser (e.g., Chrome, Firefox, or Edge)

## Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/PramodKumar-SoftwareTester/Selenium_FrameWork_Design.git](https://github.com/PramodKumar-SoftwareTester/Selenium_FrameWork_Design.git)
   ```

2. **Navigate to the project directory:**
   ```bash
   cd Selenium_FrameWork_Design
   ```

3. **Install dependencies:**
   ```bash
   mvn clean install -DskipTests
   ```

## Running Tests

### Run via Maven
```bash
mvn test
```

### Run via TestNG Suites
1. Open the project in your IDE.
2. Navigate to the `testSuites/` folder.
3. Right-click the desired `.xml` suite file and select **Run**.

### Viewing Reports
After execution, open the generated HTML report inside the `Reports/` folder in any web browser to view test results and pass/fail summaries.

## Author
* **Pramod Kumar HL** – [@PramodKumar-SoftwareTester](https://github.com/PramodKumar-SoftwareTester)
