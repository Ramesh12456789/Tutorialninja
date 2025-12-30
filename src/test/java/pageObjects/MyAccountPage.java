package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    // Logout link (only visible after login)
    @FindBy(xpath = "//a[text()='Logout']")
    WebElement lnkLogout;

    // Verify successful login
    public boolean isMyAccountPageExists() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
             wait.until(ExpectedConditions.visibilityOf(lnkLogout)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Logout properly
    public void clickLogout() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(lnkLogout)).click();
        } catch (Exception e) {
            System.out.println("Logout skipped: user not logged in");
        }
    }
}
