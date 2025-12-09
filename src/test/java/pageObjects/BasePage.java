package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	
	WebDriver driver;
	BasePage(WebDriver driver){
	 this.driver= driver;
	 PageFactory.initElements(driver, this);	
	}
	

}

// we are invoking driver here and it will be extended by all pageObject class. it is the parent class of all object class.