package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener { // its the listner class.

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;

	String repName;

	public void onStart(ITestContext testContext) {
		/*
		 * SimpleDateFormat df = new SimpleDateFormat("yyy.MM.dd.HH.ss"); Date dt= new
		 * Date(); String currentdatetimestamp = df.format(dt);
		 */

		// above three lines we can write in one single line below.

		String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date()); // current timestamp of
																						// generated
																						// report
		repName = "Test-report-" + timestamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); // specify location of the report

		sparkReporter.config().setDocumentTitle("openCart Automation Report"); // title of report
		sparkReporter.config().setReportName("openCart Functional Testing "); // name of thereport.
		sparkReporter.config().setTheme(Theme.DARK);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "openCart");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));

		String os = testContext.getCurrentXmlTest().getParameter("os"); // fetching os name from xml file
		extent.setSystemInfo("Operating System", os);

		String browser = testContext.getCurrentXmlTest().getParameter("browser"); // fetching browser name from xml file
		extent.setSystemInfo("Browser", browser);

		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups(); // FETCHING all the included
																							// groups like sanity or
																							// regression
		if (!includedGroups.isEmpty()) { // checking whether any group is included or not.
			extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName()); // creating testclass entry in the report
		test.assignCategory(result.getMethod().getGroups()); // to display groups in the report
		test.log(Status.PASS, result.getName() + " got successfully executed");
	}

	public void onTestFailure(ITestResult result) {

		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups()); // to display groups in the report
		test.log(Status.FAIL, result.getName() + " got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());

		// now we will attach the screenshot to the report.

		try {
			String imgPath = BaseClass.captureScreen(result.getName()); // created object of BaseClass and calling screenshot method and passing the failed testclass name
			test.addScreenCaptureFromPath(imgPath); // adding the screenshot to the report from the path
		} catch (Exception e1) {
			e1.printStackTrace();
		}

	}

	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups()); // to display groups in the report
		test.log(Status.SKIP, result.getName() + " got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());

	}

	public void onFinish(ITestContext context) {

		extent.flush();

		// if we want to open the report automatically after completion of test.
		String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
		File extentReport = new File(pathOfExtentReport);

		try {
			Desktop.getDesktop().browse(extentReport.toURI()); // this will open the report in the browser
		} catch (IOException e) {
			e.printStackTrace();
		}

		// to send the report through mail automatically
		// first add java email dependency
		/*
		 * try { URL url = new URL("file:///"+ System.getProperty("user.dir") +
		 * "\\reports\\" + repName); //convert report url format
		 * 
		 * //create the email message. ImageHtmlEmail email = new ImageHtmlEmail();
		 * email.setDataSourceResolver(new DataSourceUrlResolver(url));
		 * email.setHostName("smtp.googleemail.com"); email.setSmtpPort(465);
		 * email.setAuthenticator(new
		 * DefaultAuthenticator("vishal@test.com","password"));
		 * email.setSSLOnConnect(true); email.setFrom("vishal@test.com"); //sender
		 * email.setSubject("Test Results");
		 * email.setMsg("Please find the attached report...");
		 * email.addTo("pavan@test.com"); //receiver email.attach(url,
		 * "extent report","Please check report"); email.send();
		 * 
		 * } catch(Exception e) { e.printStackTrace(); }
		 */
	}
}
