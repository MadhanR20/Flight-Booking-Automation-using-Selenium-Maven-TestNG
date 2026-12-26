
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

    private final WebDriver driver;

    private final By departureCity = By.name("fromPort");
    private final By destinationCity = By.name("toPort");
    private final By findFlightsButton = By.cssSelector("input[type='submit']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openWebsite() {
        driver.get("https://blazedemo.com/");
    }

    public void selectDepartureCity(String city) {
        new Select(driver.findElement(departureCity))
                .selectByVisibleText(city);
    }

    public void selectDestinationCity(String city) {
        new Select(driver.findElement(destinationCity))
                .selectByVisibleText(city);
    }

    public void searchFlights() {
        driver.findElement(findFlightsButton).click();
    }
}
