package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccounntRegistrationTest extends BaseClass {
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() throws InterruptedException {
		
		logger.info("*****Starting TC001_AccounntRegistrationTest******");
		try {
		HomePage hp =new HomePage(driver);
		hp.clickMyAccount();
		logger.info("clicked on MyAccount link...");
		hp.clickRegister();
		logger.info("clicked on Register link...");
		
		AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details...");
		// we will take the data randomly. so that everytime new id will be generated.
		regPage.setFirstName(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		regPage.setEmail(randomString()+"@test.com"); //generate random.
		regPage.setTelephoneNumber(randomNumber());
		String Password= randomAlphanumeric();
		regPage.setPassword(Password);
		regPage.setConfirmPassword(Password);
		regPage.setSubscribeOption();
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		
		Thread.sleep(3000);
		logger.info("validating expected message...");
		String confMsg= regPage.getConfirmationMsg();
		
		if(confMsg.equals("Your Account Has Been Created!")) {
			
			Assert.assertTrue(true);
		}
		
		else {
			logger.error("Test Filed..");
			logger.debug("debug logs..");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(confMsg, "Your Account Has Been Created!!!");
	}
	
	catch(Exception e) {
		
		Assert.fail();
	}
		
		logger.info("****Finished TC001_AccounntRegistrationTest****");
	}

}
