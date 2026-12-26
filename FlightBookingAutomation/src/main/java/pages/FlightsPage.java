
package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FlightsPage {

    private final WebDriver driver;

    private final By flightRows =
            By.cssSelector("table.table tbody tr");

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getFlightCount() {
        return driver.findElements(flightRows).size();
    }

    private double getPrice(WebElement flight) {

        System.out.println("\n========== FLIGHT ROW ==========");
        System.out.println(flight.getAttribute("outerHTML"));

        List<WebElement> cells =
                flight.findElements(By.tagName("td"));

        System.out.println("Number of columns: " + cells.size());

        for (int i = 0; i < cells.size(); i++) {
            System.out.println(
                    "Column " + (i + 1) + ": " + cells.get(i).getText()
            );
        }

        if (cells.isEmpty()) {
            throw new IllegalStateException("No TD columns found");
        }

        String priceText = cells.get(cells.size() - 1)
                .getText()
                .replace("$", "")
                .replace(",", "")
                .trim();

        return Double.parseDouble(priceText);
    }

    public double getCheapestFlightPrice() {

        List<WebElement> flights =
                driver.findElements(flightRows);

        double lowestPrice = Double.MAX_VALUE;

        for (WebElement flight : flights) {
            double price = getPrice(flight);

            if (price < lowestPrice) {
                lowestPrice = price;
            }
        }

        return lowestPrice;
    }

    public void selectCheapestFlight() {

        List<WebElement> flights =
                driver.findElements(flightRows);

        WebElement cheapestFlight = null;
        double lowestPrice = Double.MAX_VALUE;

        for (WebElement flight : flights) {

            double price = getPrice(flight);

            if (price < lowestPrice) {
                lowestPrice = price;
                cheapestFlight = flight;
            }
        }

        if (cheapestFlight == null) {
            throw new IllegalStateException("No cheapest flight found");
        }

        cheapestFlight.findElement(
                By.cssSelector("input[type='submit']")
        ).click();
    }
}
