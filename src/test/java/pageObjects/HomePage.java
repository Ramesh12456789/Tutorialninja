package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // ✅ IMPORTANT
    }

    @FindBy(xpath="//span[text()='My Account']")
    WebElement lnkMyaccount;

    @FindBy(xpath="//a[text()='Register']")
    WebElement lnkRegister;
    
    @FindBy(xpath="/html/body/nav/div/div[2]/ul/li[2]/ul/li[2]/a")
    WebElement lnkLogin;

    public void clickMyAccount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(lnkMyaccount)).click();
    }

    

    public void clickRegister() {
        lnkRegister.click();
    }
    public void clickLogin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(lnkLogin)).click();
    }
    }

