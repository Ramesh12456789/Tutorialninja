package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistration extends BasePage{

	public AccountRegistration(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement txtLastname;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement txttelephone;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement txtconfirmpassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement chkdpolicy;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement btncontinue;
	
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']")
	WebElement msgconfirmation;
	
	public void setFirstname(String fname) {
		txtFirstname.sendKeys(fname);
	}
	public void setLastname(String lname) {
		txtLastname.sendKeys(lname);
	}
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	public void settelephone(String telephone) {
      txttelephone.sendKeys(telephone);
	}
	public void setpassword(String password) {
       txtpassword.sendKeys(password);
	}
	public void setconfirmpassword(String confirmpassword) {
       txtconfirmpassword.sendKeys(confirmpassword);
	}
	public void setchkdpolicy() {
         chkdpolicy.click();
}
	public void clickcontinue() {
		btncontinue.click();
	}
    public String getConfirmationMsg() {
    	try {
    		return(msgconfirmation.getText());
    	}
    		catch(Exception e) {
    			return(e.getMessage());
    		}
    	
    
    	}}


