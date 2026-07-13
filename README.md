# 🚀 Selenium Java E-Commerce Automation Framework

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.16-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.8-FF7F00?style=for-the-badge&logo=testng&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/GitHub_Actions-CI%2FCD-2088FF?style=for-the-badge&logo=github-actions&logoColor=white)
![Extent Reports](https://img.shields.io/badge/Extent_Reports-5.x-009688?style=for-the-badge)

## 📌 Project Overview
An industry-standard, robust, and highly scalable Test Automation Framework built from scratch to test E-Commerce web applications (specifically designed around **nopCommerce**). This framework leverages the **Page Object Model (POM)** design pattern alongside a **Data-Driven** approach.

## 🏗️ Architecture & Design Patterns
- **Page Object Model (POM):** UI elements and behaviors are encapsulated into independent Page Classes, abstracting the technical interactions from the Test Scripts.
- **Data-Driven Testing (DDT):** Test configurations and mock data are managed externally via `.csv` and `.properties` files, parsed dynamically via TestNG `@DataProvider`.
- **Singleton Pattern:** Used for Extent Reports Manager to ensure a single reporting instance across parallel threads.
- **ThreadLocal:** Ensures Thread-Safe WebDriver execution during parallel cross-browser testing.

## 🛠️ Technology Stack
- **Programming Language:** Java 17
- **Web Automation:** Selenium WebDriver 4.x
- **Test Runner / Framework:** TestNG
- **Build Tool:** Apache Maven
- **Driver Management:** WebDriverManager
- **Reporting:** Extent Reports 5
- **CI/CD:** GitHub Actions

## 🌟 Framework Capabilities
* **Cross-Browser Testing:** Supports execution on Chrome, Firefox, and Edge.
* **Headless Execution:** Easily configurable via `config.properties`.
* **Parallel Execution:** Native TestNG multi-threading configuration.
* **Automated Screenshot Capture:** Listeners automatically take Base64 screenshots of the UI upon test failures and attach them to the HTML report.
* **Dynamic Test Data:** Ingestion of CSV files to run identical tests with multiple datasets.
* **CI/CD Integration:** Automated workflow triggers on Push/Pull Request to the `main` branch.

## 📂 Project Structure
```text
SeleniumJenkins/
├── .github/workflows/          # GitHub Actions CI/CD Pipeline
│   └── maven.yml
├── src/
│   ├── main/java/com/nopcommerce/
│   │   ├── base/               # BaseTest (Driver setup/teardown)
│   │   ├── pages/              # Page Object Classes (HomePage, LoginPage, etc.)
│   │   └── utils/              # Utilities (CsvUtils, ExtentManager, Listeners)
│   └── test/
│       ├── java/com/nopcommerce/tests/  # Test Classes
│       └── resources/
│           ├── testdata/       # CSV/Excel Data files
│           └── config.properties # Environment configuration
├── target/                     # Build artifacts and Extent Reports
├── pom.xml                     # Maven dependencies
└── testng.xml                  # TestNG suite execution configuration
```

## 🚀 Getting Started

### Prerequisites
1. **Java Development Kit (JDK) 17** installed.
2. **Apache Maven** installed and configured in system PATH.
3. Git (Optional, for cloning).

### Local Execution
1. Clone the repository:
   ```bash
   git clone <repository_url>
   cd SeleniumJenkins
   ```
2. Run the tests natively using Maven (this bypasses the Grid and uses your local browser):
   ```bash
   # Run the Sanity Suite
   mvn clean test -DsuiteXmlFile=sanity.xml

   # Run the Regression Suite
   mvn clean test -DsuiteXmlFile=regression.xml
   ```
3. **Execution Settings**: By default, tests run invisibly in the background. To watch the browsers open and execute the steps on your screen, edit `src/test/resources/config.properties`:
   ```properties
   browser=chrome
   headless=false
   ```

### 📊 Viewing the Reports
After test execution, the Extent HTML report will be automatically generated at:
`target/ExtentReports/Report.html`

Simply open this file in any modern web browser to view your detailed pass/fail analytics, execution times, and failure screenshots.

## ♾️ Continuous Integration (CI/CD)
The project is integrated with **GitHub Actions**. Upon any push to the `main` branch, the pipeline will:
1. Provision an Ubuntu runner.
2. Checkout the codebase.
3. Setup JDK 17 and Maven caching.
4. Execute the TestNG suite headlessly.
5. Publish the resulting `ExtentReports` folder as a downloadable Artifact directly on the GitHub Actions run page.
