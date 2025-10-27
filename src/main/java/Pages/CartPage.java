package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class CartPage {

    private WebDriver webDriver;
    private WebDriverWait wait;
    private By DeleteButton = By.linkText("Delete");
    private By PlaceOrderButton = By.cssSelector("button[data-toggle='modal']");
    private By NameInput = By.id("name");
    private By CountryInput = By.id("country");
    private By CityInput = By.id("city");
    private By CreditCardInput = By.id("card");
    private By MonthInput = By.id("month");
    private By YearInput = By.id("year");
    private By PurchaseButton = By.cssSelector("button[onclick='purchaseOrder()']");



    public CartPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        wait= new WebDriverWait(webDriver, java.time.Duration.ofSeconds(10));
    }

    public CartPage placeorder() {
        wait.until(ExpectedConditions.elementToBeClickable(DeleteButton));
        webDriver.findElement(PlaceOrderButton).click();
        return this;
    }
    public CartPage fillOrderForm(String name, String country, String city, String creditCard, String month, String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(NameInput));
        webDriver.findElement(NameInput).sendKeys(name);
        webDriver.findElement(CountryInput).sendKeys(country);
        webDriver.findElement(CityInput).sendKeys(city);
        webDriver.findElement(CreditCardInput).sendKeys(creditCard);
        webDriver.findElement(MonthInput).sendKeys(month);
        webDriver.findElement(YearInput).sendKeys(year);
        return this;
    }
    public CartPage clickPurchase() {
        wait.until(ExpectedConditions.elementToBeClickable(PurchaseButton));
        webDriver.findElement(PurchaseButton).click();
        return this;
    }
    public String getConfirmationText() {
        By confirmationTextLocator = By.cssSelector("div[tabindex] > h2");
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationTextLocator));
        return webDriver.findElement(confirmationTextLocator).getText();
    }
    public String cartParagraph() {
        By paragraphLocator = By.cssSelector("p[style]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(paragraphLocator));

        return webDriver.findElement(paragraphLocator).getText();
    }
    public HomePage closeConfirmation() {
        By okButtonLocator = By.cssSelector("button[tabindex='1']");
        wait.until(ExpectedConditions.elementToBeClickable(okButtonLocator));
        webDriver.findElement(okButtonLocator).click();
        return new HomePage(webDriver);
    }
}
