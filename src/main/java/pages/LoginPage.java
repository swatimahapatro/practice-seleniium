package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.log;

public class LoginPage {
	private WebDriver driver;
	
	@FindBy(id="Email")
	WebElement usernameTextBox;
	
	@FindBy(id="Password")
	WebElement passwordBox;
	
	@FindBy(xpath="//*[@id=\"main\"]/div/div/div/div[2]/div[1]/div/form/div[3]/button")
	WebElement logIn;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void enterUserName(String userName)
	{
		usernameTextBox.clear();
		usernameTextBox.sendKeys(userName);
	}
	
	public void enterPassword(String password)
			{	
				passwordBox.clear();
				passwordBox.sendKeys(password);
			}
	
	public void clickLogIn() {
		log.info("clicking login button...");
		logIn.click();
	}
}
