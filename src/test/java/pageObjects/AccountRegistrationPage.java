package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css = "input#input-firstname")
	WebElement txtFirstName;
	
	@FindBy(css = "input#input-lastname")
	WebElement txtLastName;
	
	@FindBy(css = "input#input-email")
	WebElement txtEmail;
	
	@FindBy(css = "input#input-telephone")
	WebElement txtTelephone;
	
	@FindBy(css = "input#input-password")
	WebElement txtPassword;
	
	@FindBy(css = "input#input-confirm")
	WebElement txtConfirmPassword;
	
	@FindBy(css= "input[value='0']")
	WebElement radSubscribe;
	
	@FindBy(css = "input[type='checkbox']")
	WebElement chkPolicy;
	
	@FindBy(css = "input[type='submit']")
	WebElement btnContinue;
	
	@FindBy(xpath= "//div[@id='content']/h1")
	WebElement txtConfirmMsg;
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);	
	}
	
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);	
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);	
	}
	
	public void setTelephoneNumber(String tel) {
		txtTelephone.sendKeys(tel);	
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);	
	}
	
	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);	
	}
	
	public void setSubscribeOption() {
		radSubscribe.click();
	}
	
	public void setPrivacyPolicy() {
		chkPolicy.click();
	}
	
	public void clickContinue() {
		// sol1
		btnContinue.click();
		
		//sol2
		//btnContinue.submit();
		
		//sol3
		// Actions act = new Actions(driver);
		// act.moveToElement(btnContinue).click().perform();
		
		//sol4
		//JavaScriptExecutor js = (JavaScriptExecutor) driver;
		// js.executeSript("argument[0].click;", btnContinue);
		
		//sol5
		//btnContinue.sendKeys(Keys.RETURN);  
		
		//SOL6
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
		
	}
	
	public String getConfirmationMsg() {
		try {
		return txtConfirmMsg.getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
	
	
 
}
