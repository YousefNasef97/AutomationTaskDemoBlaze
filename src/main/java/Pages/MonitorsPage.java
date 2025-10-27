package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MonitorsPage {

    private WebDriver webDriver;
    private WebDriverWait wait;
    private By AppleMonitor= By.linkText("Apple monitor 24");


    public MonitorsPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        wait= new WebDriverWait(webDriver, java.time.Duration.ofSeconds(10));
    }
    public ProductPage clickAppleMonitor() {
        wait.until(ExpectedConditions.elementToBeClickable(AppleMonitor));
        webDriver.findElement(AppleMonitor).click();
        return new ProductPage(webDriver);
    }
}
