package org.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utils.HelperClass;

public class DemoQaPojo extends HelperClass{
	
	public DemoQaPojo() {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="firstname")
	private WebElement frstname;
	
	@FindBy(id="lastname")
	private WebElement lstname;
	
	@FindBy(id="userName")
	private WebElement user;
	
	@FindBy(id="password")
	private WebElement pass;
	
	@FindBy(id="g-recaptcha")
	private WebElement robot;
	
	@FindBy(id="register")
	private WebElement regbutton;

	public WebElement getFrstname() {
		return frstname;
	}

	public WebElement getLstname() {
		return lstname;
	}

	public WebElement getUser() {
		return user;
	}

	public WebElement getPass() {
		return pass;
	}

	public WebElement getRobot() {
		return robot;
	}

	public WebElement getRegbutton() {
		return regbutton;
	}

}
