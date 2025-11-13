package org.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utility.BaseClass;

public class LoginPom extends BaseClass{

	public LoginPom() {
		PageFactory.initElements(driver, this);
	}
	
	@CacheLookup
	@FindBy(xpath="//input[@id='email']")
	private WebElement username;

	public WebElement getUsername() {
		return username;
	}

	public void setUsername(String username) {
		
		this.username.sendKeys(username);
	}
	
	
	
	
}
