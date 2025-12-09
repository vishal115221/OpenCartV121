package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css= "#input-email")
	WebElement txtEmailAddress;
	
	@FindBy(css= "#input-password")
	WebElement txtPassword;
	
	@FindBy(xpath= "//input[@type='submit']")
	WebElement btnLogin;

	
	public void setEmailAddres(String email) {
		txtEmailAddress.sendKeys(email);
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void clickLogin() {
		btnLogin.click();
	}
}
