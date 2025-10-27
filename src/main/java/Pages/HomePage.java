package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private WebDriver webDriver;
    private By LogoutBtn = By.id("logout2");
    private By LoginBtn = By.id("login2");
    private By MonitorsCategory = By.linkText("Monitors");
    private WebDriverWait wait;

    public HomePage(WebDriver webDriver) {
        this.webDriver = webDriver;
        wait= new WebDriverWait(webDriver, Duration.ofSeconds(10));

    }

    public LandingPage clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(LogoutBtn));
        webDriver.findElement(LogoutBtn).click();
        return new LandingPage(webDriver);
    }
    public boolean isLoginButtonDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginBtn));
        return webDriver.findElement(LoginBtn).isDisplayed();
    }
    public MonitorsPage clickMonitorsCategory() {
        wait.until(ExpectedConditions.elementToBeClickable(MonitorsCategory));
        webDriver.findElement(MonitorsCategory).click();
        return new MonitorsPage(webDriver);
    }
}
