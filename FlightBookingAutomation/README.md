# Flight Booking Automation

Intermediate-level UI automation framework using **Java 17, Selenium WebDriver, Maven, TestNG, and Page Object Model (POM)**.

## Application under test

[BlazeDemo](https://blazedemo.com/) is a public flight-booking practice application. This project automates its sample booking flow. It does not make a real airline reservation or process a real payment.

## Automated scenario

1. Open the BlazeDemo homepage.
2. Select Boston as the departure city and London as the destination.
3. Search for available flights.
4. Read the flight results table and select the cheapest flight.
5. Enter sample passenger and payment-form data.
6. Submit the booking.
7. Verify the confirmation message and confirmation table.

## Requirements

- JDK 17 or newer
- IntelliJ IDEA (or another Java IDE)
- Maven 3.8+
- Google Chrome

Selenium 4.38 includes Selenium Manager, which can automatically resolve the browser driver in a standard local setup. An internet connection may be needed on the first run.

## Run the project

From the project root:

```bash
mvn clean test
```

Or open `pom.xml` in IntelliJ, load Maven changes, then run `FlightBookingTest`.

## Project structure

```text
FlightBookingAutomation/
├── pom.xml
├── testng.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/
    │       ├── base/
    │       │   └── DriverFactory.java
    │       ├── pages/
    │       │   ├── HomePage.java
    │       │   ├── FlightsPage.java
    │       │   ├── PurchasePage.java
    │       │   └── ConfirmationPage.java
    │       └── utils/
    │           └── ScreenshotUtil.java
    └── test/
        └── java/
            └── tests/
                ├── BaseTest.java
                └── FlightBookingTest.java
```

## Test output

- Maven / Surefire reports: `target/surefire-reports/`
- Failure screenshots: `test-output/screenshots/`

## Notes

- The sample card number is dummy form data for the practice site only.
- The test relies on the current BlazeDemo page structure. If the demo site changes, update the locators in the relevant Page Object class.
- The framework uses one browser instance per test method. Parallel execution is not enabled in this starter project.
