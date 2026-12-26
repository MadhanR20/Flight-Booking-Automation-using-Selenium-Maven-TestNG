package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {

    private final WebDriver driver;

    private final By confirmationMessage = By.tagName("h1");
    private final By confirmationTable = By.cssSelector("table.table");

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText().trim();
    }

    public boolean isBookingConfirmed() {
        return driver.findElement(confirmationTable).isDisplayed();
    }
}
