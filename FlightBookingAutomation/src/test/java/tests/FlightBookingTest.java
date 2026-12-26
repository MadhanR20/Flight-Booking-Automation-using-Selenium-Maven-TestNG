
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.FlightsPage;
import pages.PurchasePage;
import pages.ConfirmationPage;

public class FlightBookingTest extends BaseTest {

    @Test
    public void verifyFlightBooking() throws InterruptedException {

        // Initialize page objects
        HomePage homePage = new HomePage(driver);
        FlightsPage flightsPage = new FlightsPage(driver);
        PurchasePage purchasePage = new PurchasePage(driver);
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);

        // Step 1: Open website
        homePage.openWebsite();
        Thread.sleep(2000);

        // Step 2: Select departure city
        homePage.selectDepartureCity("Boston");
        Thread.sleep(2000);

        // Step 3: Select destination city
        homePage.selectDestinationCity("London");
        Thread.sleep(2000);

        // Step 4: Search flights
        homePage.searchFlights();
        Thread.sleep(2000);

        // Step 5: Find cheapest flight
        double cheapestPrice = flightsPage.getCheapestFlightPrice();

        System.out.println("Cheapest Flight Price: $" + cheapestPrice);
        Thread.sleep(2000);

        // Step 6: Select cheapest flight
        flightsPage.selectCheapestFlight();
        Thread.sleep(2000);

        // Step 7: Enter passenger details (5 arguments)
        purchasePage.enterPassengerDetails(
                "Madhan",
                "Salem",
                "Tamil Nadu",
                "636001",
                "India"
        );
        Thread.sleep(2000);

        // Step 8: Purchase flight
        purchasePage.purchaseFlight();
        Thread.sleep(2000);

        // Step 9: Verify booking confirmation
        String confirmationMessage =
                confirmationPage.getConfirmationMessage();

        System.out.println("Confirmation: " + confirmationMessage);

        Assert.assertTrue(
                confirmationMessage.toLowerCase().contains("thank"),
                "Booking confirmation was not displayed"
        );

        Thread.sleep(3000);

        System.out.println("Flight booking test completed successfully!");
    }
}
