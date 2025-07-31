package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	
	private By usernameTextBox=By.id("Email");
	private By passwordBox=By.id("Password");
	
	private By logIn=By.xpath("//*[@id=\"main\"]/div/div/div/div[2]/div[1]/div/form/div[3]/button");
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enterUserName(String userName)
	{
		driver.findElement(usernameTextBox).clear();
		driver.findElement(usernameTextBox).sendKeys(userName);
	}
	
	public void enterPassword(String password)
			{	
				driver.findElement(passwordBox).clear();
				driver.findElement(passwordBox).sendKeys(password);
			}
	
	public void clickLogIn() {
		driver.findElement(logIn).click();
	}
}
