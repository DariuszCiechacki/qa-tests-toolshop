# QA Tests - Toolshop Demo

Automated UI test suite for the [Practice Software Testing Toolshop](https://practicesoftwaretesting.com/) demo application. The project uses Playwright for Java with JUnit 5 to exercise browser flows, model pages/components, and publish Allure-compatible test results.

## Tech Stack

- **Java + Maven** - project build and dependency management (`toolshop-tests`).
- **Playwright for Java** - browser automation through a shared UI framework dependency.
- **JUnit 5** - test execution, extensions, and parallel configuration.
- **Allure JUnit 5** - rich test result metadata and reporting.
- **GitHub Actions** - CI execution on pushes to `main`.
- **Checkstyle / Google Java Style** - code style configuration inherited/used by the build setup.

The project depends on `io.github.dariuszciechacki:ui-playwright:1.0-SNAPSHOT`, resolved from GitHub Packages at `https://maven.pkg.github.com/dariuszciechacki/qa-fwk-playwright-java`.

## Prerequisites

- Java installed locally. CI runs with Temurin **Java 25**.
- Maven installed and available on your `PATH`.
- Access to GitHub Packages if Maven dependency resolution requires authentication for the custom `ui-playwright` package. Configure Maven credentials for repository id `github` in your local Maven `settings.xml` using a GitHub username and token with package read access.
- Node/npm only when installing native Playwright browser dependencies on Linux with `npx playwright install-deps`.
- Allure CLI if you want to serve reports locally with `allure serve`.

## Setup

1. Clone the repository.
2. Ensure Java and Maven are available:

   ```bash
   java -version
   mvn -version
   ```

3. If needed, configure Maven access to GitHub Packages for repository id `github`.
4. On Linux machines, install Playwright system dependencies:

   ```bash
   npx playwright install-deps
   ```

## Common Commands

Run the complete Maven verification lifecycle:

```bash
mvn clean verify
```

Run tests only:

```bash
mvn test
```

Clean build outputs:

```bash
mvn clean
```

Install Playwright Linux dependencies when required:

```bash
npx playwright install-deps
```

Open the Allure report from generated results:

```bash
allure serve target/allure-results
```

## Configuration

Playwright runtime settings are defined in `src/main/resources/playwright-config.yml`:

- Browser: `chromium`, bundled channel by default, headless mode enabled.
- Context: HTTPS errors ignored, `en-US` locale, `1920x1080` viewport.
- Page: `10000ms` default action timeout and `20000ms` navigation timeout.
- Debugging: screenshots are captured on failure.

JUnit parallel execution is configured in `src/test/resources/junit-platform.properties` with fixed parallelism of `3`.

## Allure Reporting

Allure results are written to:

```text
target/allure-results
```

The output location is configured in `src/test/resources/allure.properties`. Tests can use Allure annotations such as `@Epic`, `@Feature`, `@Story`, `@Severity`, and `@Step` to enrich reports.

## Project Structure

```text
.
├── pom.xml                                      # Maven project, dependencies, and GitHub Packages repository
├── src/main/java/io/github/qa/toolshop/         # Shared Playwright context and UI abstractions
│   ├── PlaywrightContext.java                   # Access to current Playwright Page and BrowserContext
│   ├── component/                               # Reusable UI component abstractions
│   └── page/                                    # Page object base classes and concrete pages
├── src/main/resources/playwright-config.yml     # Browser, context, page, and debugging configuration
├── src/test/java/io/github/qa/toolshop/test/    # JUnit 5 UI tests
│   ├── BaseTest.java                            # Common test base with Playwright and Allure extensions
│   └── OpenHomepageTest.java                    # Example home page smoke test
├── src/test/resources/                          # JUnit and Allure test runtime configuration
├── etc/checkstyle.xml                           # Checkstyle rules
└── .github/workflows/run-tests.yml              # GitHub Actions test workflow
```

## Continuous Integration

The GitHub Actions workflow `Run Playwright Tests` runs on pushes to `main`:

1. Checks out the repository.
2. Sets up Temurin Java 25 with Maven caching and GitHub Packages credentials.
3. Installs Playwright Linux dependencies with `npx playwright install-deps`.
4. Executes `mvn -B clean verify`.

## Adding Tests and Page Objects

- Add new tests under `src/test/java/io/github/qa/toolshop/test/` and extend `BaseTest`.
- Keep browser access through `page()` and `context()` inherited from `PlaywrightContext`.
- Add page objects under `src/main/java/io/github/qa/toolshop/page/` and extend `ToolshopPage`.
- Add reusable components under `src/main/java/io/github/qa/toolshop/component/` and extend `ToolshopComponent`.
- Use Allure annotations to describe user journeys and steps in reports.
- Follow the existing package structure and Java formatting conventions.
