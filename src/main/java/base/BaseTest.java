package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import utils.EmailUtils;
import utils.ExtentReportManager;
import utils.log;

public class BaseTest {
	protected WebDriver driver;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	@BeforeSuite
	public void staupReport() {
		extent= ExtentReportManager.getReportInstance();
	}
	
	@AfterSuite
	public void teardownReport() {
		extent.flush();
		String reportpath=ExtentReportManager.reportPath;
		EmailUtils.sendTestReport(reportpath);
	}
	
	@BeforeMethod
	public void setUp() {
		log.info("setting up web driver...");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		log.info("navigating to test url...");
		driver.get("https://admin-demo.nopcommerce.com/login");		
	}
	
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			String screenshotPath= ExtentReportManager.captureScreenshot(driver, "LoginFailure");
			test.fail("Test failed...check screenshot",MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

		}
		
		log.info("closing browser");
		driver.quit();
	}
}
