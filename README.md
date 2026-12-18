# Test Automation Framework

A web test automation framework built with **Java, Selenium WebDriver, and TestNG**, structured around the **Page Object Model** for maintainable, readable tests.

## Highlights

- **Page Object Model** — page classes encapsulate locators and actions; tests read like user scenarios.
- **Data-driven testing** — test data lives in external JSON files, separate from test logic.
- **Cross-browser execution** — runs on Chrome, Firefox, and Edge.
- **Stable interactions** — explicit waits instead of fixed sleeps.
- **CI** — GitHub Actions runs the TestNG regression suite on push and pull request.

## Covered scenarios

Search, forms and tables, checkboxes, file upload, and drag-and-drop interactions.

## Tech stack

Java · Selenium WebDriver · TestNG · Maven · GitHub Actions

## Run locally

```bash
mvn test
```

Browser selection and suite configuration live in the TestNG suite file.
