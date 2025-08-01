# 🧪 Janitri Login Page Automation (QA Internship Assignment)

This project is part of the Janitri QA Internship assignment. It automates UI testing of the login page at [https://dev-dash.janitri.in](https://dev-dash.janitri.in) using **Java**, **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)**.

---

## 📂 Project Structure

```
JanitriLoginAutomation/
├── pom.xml
├── testng.xml
├── src/
│   ├── main/java/pages/LoginPage.java
│   └── test/java/
│       ├── base/BaseTest.java
│       └── tests/LoginTests.java
```

---

## 🚀 Technologies Used

- Java
- Selenium WebDriver
- Maven
- TestNG
- Page Object Model (POM)

---

## ✅ Test Scenarios Covered

| Type       | Description                                           |
|------------|-------------------------------------------------------|
| Functional | Login with valid credentials                          |
| Negative   | Empty fields or invalid credentials show error        |
| UI         | Password masking toggle works                         |
| UI         | Presence of login form elements (email, password)     |
| Boundary   | Max input length checks for fields                    |

---

## 📜 How to Run

### 1. Clone or download this repo:
```bash
git clone https://github.com/YOUR_USERNAME/janitri-login-automation.git
cd janitri-login-automation
```

### 2. Run tests via Maven
```bash
mvn clean test
```

> Chrome browser will launch and execute the tests.

---

## 🧪 Test Reports

Test results are shown in the console via TestNG. You may integrate ExtentReports or Allure for HTML-based reporting in future enhancements.

---

## 📦 Dependencies

All dependencies are defined in `pom.xml`:
- `selenium-java`
- `testng`

---

## 👤 Author

**Anjani Kumar**

