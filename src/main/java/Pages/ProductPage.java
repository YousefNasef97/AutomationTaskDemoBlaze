package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    private WebDriver webDriver;
    private WebDriverWait wait;
    private By AddToCartBtn= By.linkText("Add to cart");
    private By CartLink= By.id("cartur");

    public ProductPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        wait= new WebDriverWait(webDriver, java.time.Duration.ofSeconds(10));
    }
    public ProductPage addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(AddToCartBtn));
        webDriver.findElement(AddToCartBtn).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        return this;
    }
    public CartPage goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(CartLink));
        webDriver.findElement(CartLink).click();
        return new CartPage(webDriver);
    }
}
