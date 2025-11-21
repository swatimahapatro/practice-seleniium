package tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import utils.Excelutils;
import utils.ExtentReportManager;
import utils.log;

public class LoginTest extends BaseTest  {
	
	@DataProvider(name="LoginData")
	public Object[][] getLoginData() throws IOException{
		String filePath=System.getProperty("user.dir")+"/excel/data.xlsx";
		Excelutils.loadExcel(filePath,"Sheet1");
		int rowCount=Excelutils.getRowCount();
		Object[][] data= new Object[rowCount-1][2];
		for(int i=1;i<rowCount;i++) {
			data[i-1][0]=Excelutils.getCellData(i, 0);
			data[i-1][1]=Excelutils.getCellData(i, 1);
		}
		Excelutils.closeExcel();
		return data;
	}
	
	@Test(dataProvider="LoginData")
	public void testValidLogin(String username,String password) {
		log.info("starting login test...");
		test = ExtentReportManager.createTest("Login Test");
		test.info("Navigating to Url");
		LoginPage loginPage=new LoginPage(driver);
		log.info("adding credential...");
		test.info("adding credentials");
		//loginPage.enterUserName("admin@yourstore.com");
		//loginPage.enterPassword("admin");
		loginPage.enterUserName(username);
		loginPage.enterPassword(password);
		log.info("starting login test...");
		test.info("clicking login test");
		Assert.assertEquals(driver.getTitle(),"just a moment...");
		
		//test.pass("login successful");
		loginPage.clickLogIn();
		
	}

}
