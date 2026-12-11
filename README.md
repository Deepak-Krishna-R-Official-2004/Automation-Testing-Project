<div align="center">

# 🛒 Kartly: Selenium E-commerce Test Automation Framework

**A Java + Selenium WebDriver + TestNG framework that automates the main user journeys of an e-commerce website, built with the Page Object Model.**

🧪 **125 automated test methods** &nbsp;|&nbsp; 📦 **9 modules** &nbsp;|&nbsp; 📊 **Data-driven with Excel and DataProviders** &nbsp;|&nbsp; 📸 **Screenshot on failure**

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.35-43B02A?style=flat-square&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.11-red?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?style=flat-square&logo=apachemaven)

</div>

---

## 📌 Overview

Kartly is a demo e-commerce website that I created using AI and deployed on Vercel, so I could practise automation on a realistic shop: search, product pages, cart, checkout and user account.

🔗 **Application under test:** https://u2jawz-o044rhvzc-arcadawebapps2.vercel.app/

This repository is the automation framework I wrote to test it.

---

## 🛠️ Tech Stack

| Tool | Used for |
| :--- | :--- |
| ☕ **Java 21** | Programming language |
| 🌐 **Selenium WebDriver 4** | Browser automation |
| ✅ **TestNG** | Test runner, assertions, soft assertions, DataProviders, listeners |
| 📦 **Maven** | Build and dependency management |
| 🚗 **WebDriverManager** | Downloads the right browser driver automatically |
| 📊 **Apache POI** | Reading test data from Excel |
| 📈 **ExtentReports** | HTML test report with screenshots of failures |

---

## 🧪 What Is Tested

| Module | Test methods | Examples of what is checked |
| :--- | :---: | :--- |
| 🏠 Home | 30 | Header, logo and cart navigation, category bar, hero carousel, Today's Deals countdown, Trending, New Arrivals, footer links |
| 🔍 Search | 18 | Results for 3 search terms, all 7 sort options, grid and list view, price filters and URL parameters |
| 🔐 Login | 2 | Excel-driven logins and the demo account login |
| 📝 Registration | 1 | Excel-driven sign-up with several accounts |
| 📦 Product | 13 | Product info and price, image gallery, colour and quantity, delivery pincode check (3 pincodes), offers, Add to Cart, Buy Now |
| 🛒 Cart | 13 | Items, prices, increase and decrease quantity, remove item, totals and price summary |
| 🫙 Empty Cart | 4 | Empty state message and "Start shopping" navigation |
| 💳 Checkout | 32 | Checkout steps, saved address, all 5 payment methods (UPI, card, net banking, wallet, COD), UPI ID entry, navigation between steps |
| 👤 Profile | 12 | User details, account statistics, recent order, account navigation, sign out |
| **Total** | **125** | Data-driven tests run once per data row, so a full run executes more than 125 tests |

---

## 🏗️ Framework Design

```mermaid
flowchart LR
    X[testng.xml] --> T[Test classes]
    T --> B[BaseTest<br/>setup and teardown]
    B --> D[DriverFactory<br/>Chrome / Firefox / Edge]
    B --> C[ConfigReader<br/>Config.Properties]
    T --> P[Page Objects<br/>locators and actions]
    P --> W[WaitUtility / ScrollUtility]
    T --> E[ExcelUtility and DataProviders<br/>test data]
    X --> L[ExtentReportListener<br/>HTML report]
```

**Key features**

- **Page Object Model:** each page has its own class with its locators and actions, so a UI change only needs fixing in one place
- **Stable locators:** elements are found with `data-testid` attributes rather than fragile XPaths
- **Config-driven:** browser, URL and wait times live in `Config.Properties`, nothing is hard-coded in the tests
- **Cross-browser:** switch between Chrome, Firefox and Edge by changing one line
- **Data-driven testing:** login and registration data come from Excel (Apache POI), search terms and pincodes from TestNG DataProviders
- **Explicit waits** through a reusable `WaitUtility`
- **Soft assertions** where one test checks several things on a page
- **Failure evidence:** a screenshot is saved for every failed test and attached to the HTML report

---

## 📂 Project Structure

```text
Automation-Testing-Project
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── Base            BaseTest: opens and closes the browser for each test
│   │   │   ├── DrivesFactory   DriverFactory: creates the browser driver
│   │   │   ├── Pages           9 page object classes
│   │   │   └── Utilities       Config, Excel, wait, scroll and screenshot helpers
│   │   └── resources
│   │       └── Config.Properties
│   │
│   └── test
│       ├── java
│       │   ├── tests           9 test classes
│       │   ├── DataProviders   search terms and pincodes
│       │   └── listeners       ExtentReports listener
│       └── resources
│           └── test-data.xlsx  login and registration data
│
├── pom.xml
└── testng.xml
```

Screenshots (`ScreenShots/`) and the HTML report (`reports/`) are created when the tests run.

---

## 🚀 How to Run

**Prerequisites:** Java 21, Maven and Google Chrome.

```bash
git clone https://github.com/Deepak-Krishna-R-Official-2004/Automation-Testing-Project.git
cd Automation-Testing-Project
mvn clean test
```

To run a single module:

```bash
mvn test -Dtest=CartTest
```

To use another browser, change `browser=chrome` to `firefox` or `edge` in `src/main/resources/Config.Properties`.

**In Eclipse or IntelliJ:** import it as an existing Maven project, then right-click `testng.xml` → Run As → TestNG Suite.

---

## 📊 Reports

After a run, open:

- `reports/Kartly-Test-Report.html`: ExtentReports dashboard with pass and fail counts per module, error details and a screenshot for each failure
- `ScreenShots/`: screenshots of failed tests, named `testName_date_time.png`
- `target/surefire-reports/`: the standard TestNG reports

---

## 📚 What I Learned

- Designing a maintainable framework with the Page Object Model and separating test logic from page actions
- Handling dynamic content (carousels, countdown timers, toasts) with explicit waits instead of fixed sleeps
- Building data-driven tests from Excel and DataProviders
- Making failures easy to debug with screenshots and an HTML report

---

## 👨‍💻 About Me

I'm **Deepak Krishna R**, a fresher software tester based in Chennai.

- 🧪 [NexusOS](https://github.com/Deepak-Krishna-R-Official-2004/NexusOS-Manual-Testing-Project): manual testing project with 510 executed test cases and 51 logged defects
- 📮 [Restful-Booker API Testing](https://github.com/Deepak-Krishna-R-Official-2004/restful-booker-api-testing): API testing with Postman and Newman
- 🔗 [LinkedIn](https://www.linkedin.com/in/deepak-krishna-r2004)

<div align="center">

⭐ If you found this project useful, consider giving it a star.

</div>
