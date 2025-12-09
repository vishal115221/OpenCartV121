package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

     
	@Test(dataProvider="LoginData" ,dataProviderClass= DataProviders.class, groups="Datadriven")  //dataProviderClass= DataProviders.class is giving to locate data provider class as its in diff class.
	public void verify_loginDDT(String email, String pwd, String exp) {

		logger.info("*****Starting TC003_LoginDDT*****");
		try {
		// Homepage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();

		// login
		LoginPage lp = new LoginPage(driver);
		lp.setEmailAddres(email);
		lp.setPassword(pwd);
		lp.clickLogin();

		// MyAccount

		MyAccountPage mapage = new MyAccountPage(driver);
		boolean target = mapage.isMyAccountPageExist();
		
		/*
		 * Data is valid - login successs - test pass -logout 
		 * Data is valid -- login failed - test fail;
		 * 
		 * Data is invalid - login success - test fail - logout
		 *  Data is invalid - login failed - test pass
		 */
		
		if(exp.equalsIgnoreCase("Valid")) {
			if(target==true) {
				Assert.assertTrue(true);
				mapage.clickLogout();
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(target==true) {
			mapage.clickLogout();
			Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("*****finished TC003_LoginDDT*****");
	}
}
