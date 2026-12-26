
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {

    private final WebDriver driver;

    private final By passengerName = By.id("inputName");
    private final By address = By.id("address");
    private final By city = By.id("city");
    private final By state = By.id("state");
    private final By zipCode = By.id("zipCode");
    private final By cardType = By.id("cardType");
    private final By creditCardNumber = By.id("creditCardNumber");
    private final By nameOnCard = By.id("nameOnCard");
    private final By rememberMe = By.id("rememberMe");
    private final By purchaseButton = By.cssSelector("input[type='submit']");

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterPassengerDetails(
            String name,
            String passengerAddress,
            String passengerCity,
            String passengerState,
            String passengerZipCode) {

        driver.findElement(passengerName).sendKeys(name);
        driver.findElement(address).sendKeys(passengerAddress);
        driver.findElement(city).sendKeys(passengerCity);
        driver.findElement(state).sendKeys(passengerState);
        driver.findElement(zipCode).sendKeys(passengerZipCode);
    }

    public void enterPaymentDetails(String cardNumber, String cardHolderName) {
        new Select(driver.findElement(cardType)).selectByVisibleText("Visa");
        driver.findElement(creditCardNumber).sendKeys(cardNumber);
        driver.findElement(nameOnCard).sendKeys(cardHolderName);
    }

    public void selectRememberMe() {
        if (!driver.findElement(rememberMe).isSelected()) {
            driver.findElement(rememberMe).click();
        }
    }

    public void purchaseFlight() {
        driver.findElement(purchaseButton).click();
    }
}
