package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "input-email") // Replace with actual locator
    WebElement txtEmail;

    @FindBy(id = "input-password") // Replace with actual locator
    WebElement txtPassword;

    @FindBy(xpath = "//input[@value='Login']") // Replace with actual locator
    WebElement btnLogin;

    @FindBy(xpath = "//h2[text()='Returning Customer']") // Login page identifier
    WebElement loginFormHeading;

    public void setEmail(String email) {
        txtEmail.clear();
        txtEmail.sendKeys(email);
    }

    public void setPassword(String password) {
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void clicklogin() {
        btnLogin.click();
    }

    public boolean isLoginPageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(loginFormHeading));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
