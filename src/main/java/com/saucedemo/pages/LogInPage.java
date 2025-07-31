package com.saucedemo.pages;

import org.openqa.selenium.By;

public class LogInPage extends BasePage{
	
	private By usernameField = By.id("username");
	private By passwordField=By.id("password");
	private By loginButton=By.id("login-button");
	private By errorPages=By.xpath("#login_button_container h3");
	
	public void setUserName(String username) {
		set(usernameField,username);
	}
	
	public void setPassword(String password) {
		set(passwordField,password);
	}
	
	public void clickLoginButton() {
		click(loginButton);
	}
}
