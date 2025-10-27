package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LandingPage {

    private WebDriver webDriver;

    private WebDriverWait wait;

    private By SignupBtn = By.cssSelector("a[data-target='#signInModal']");
    private By UsernameTxt = By.id("sign-username");
    private By PasswordTxt = By.id("sign-password");
    private By SignupConfirmBtn = By.cssSelector("button[onclick='register()']");
    private By LoginBtn = By.id("login2");
    private By LoginConfirmBtn = By.cssSelector("button[onclick='logIn()']");
    private By usernameLoginTxt = By.id("loginusername");
    private By passwordLoginTxt = By.id("loginpassword");


    public LandingPage(WebDriver webDriver) {
        this.webDriver = webDriver;
        wait= new WebDriverWait(webDriver, Duration.ofSeconds(10));
    }

    public LandingPage clickSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(SignupBtn));
        webDriver.findElement(SignupBtn).click();
        return this;
    }

    public LandingPage enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(UsernameTxt));
        webDriver.findElement(UsernameTxt).sendKeys(username);
        return this;
    }

    public LandingPage enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordTxt));
        webDriver.findElement(PasswordTxt).sendKeys(password);
        return this;
    }

    public HomePage clickSignupConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(SignupConfirmBtn));
        webDriver.findElement(SignupConfirmBtn).click();
        new WebDriverWait(webDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.alertIsPresent());
        return new HomePage(webDriver);
    }
    public String getAlertText() {
        wait.until(ExpectedConditions.alertIsPresent());
        String alertText = webDriver.switchTo().alert().getText();
        webDriver.switchTo().alert().accept();
        return alertText;
    }

    public LandingPage clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtn));
        webDriver.findElement(LoginBtn).click();
        return this;
    }

    public void clickLoginConfirm() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginConfirmBtn));
        webDriver.findElement(LoginConfirmBtn).click();
    }
    public String getUsernameText() {
        By loggedInUser = By.id("nameofuser");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUser));
        return webDriver.findElement(loggedInUser).getText();
    }

    public LandingPage enterLoginUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameLoginTxt));
        webDriver.findElement(usernameLoginTxt).sendKeys(username);
        return this;
    }
    public LandingPage enterLoginPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordLoginTxt));
        webDriver.findElement(passwordLoginTxt).sendKeys(password);
        return this;
    }



}
