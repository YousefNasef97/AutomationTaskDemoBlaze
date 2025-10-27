import Utilities.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.FileNotFoundException;
import java.time.Duration;
import Utilities.JsonReader;

public class Cases {
    User userData = JsonReader.getUserFromJson("src\\main\\resources\\Data.json");
    WebDriver webDriver;

    public Cases() throws FileNotFoundException {
    }

    @BeforeMethod
    public void setup() {
        webDriver=new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        webDriver.manage().window().maximize();
        webDriver.get("https://www.demoblaze.com/");
    }
    @AfterMethod
    public void tearDown() {
        webDriver.quit();
    }
    @Test (priority = 1)
    public void registerUserTC() {
        new Pages.LandingPage(webDriver)
                .clickSignup()
                .enterUsername(userData.getUsername())
                .enterPassword(userData.getPassword())
                .clickSignupConfirm();
        Assert.assertEquals(new Pages.LandingPage(webDriver).getAlertText(),"Sign up successful.");
    }
    @Test (priority = 2)
    public void validLoginTC() {
        new Pages.LandingPage(webDriver)
                .clickLogin()
                .enterLoginUsername(userData.getUsername())
                .enterLoginPassword(userData.getPassword())
                .clickLoginConfirm();
        Assert.assertEquals(new Pages.LandingPage(webDriver).getUsernameText(),"Welcome "+userData.getUsername());
    }
    @Test (priority = 3)
    public void logoutTC() {
        validLoginTC();
        new Pages.HomePage(webDriver)
                .clickLogout();
        Assert.assertTrue(new Pages.HomePage(webDriver).isLoginButtonDisplayed());
    }
    @Test   (priority = 4)
    public void createOrderTC() {
        validLoginTC();
        new Pages.HomePage(webDriver)
                .clickMonitorsCategory().clickAppleMonitor().addToCart().goToCart().placeorder().fillOrderForm(
                        "Customer",
                        "Egypt",
                        "Giza",
                        "123456789",
                        "October",
                        "2025"
                ).clickPurchase();
        Assert.assertTrue(new Pages.CartPage(webDriver).getConfirmationText().contains("Thank you for your purchase!"));
        new Pages.CartPage(webDriver).closeConfirmation();
    }


}
