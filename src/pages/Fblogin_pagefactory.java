package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Fblogin_pagefactory {
	
	WebDriver dr;
	@FindBy(id="email") WebElement fbemail;
	@FindBy(id="pass")  WebElement fbpass;
	@FindBy(name="login")  WebElement fblogin;
	
	public Fblogin_pagefactory(WebDriver dr)
	{
		this.dr=dr;
		PageFactory.initElements(dr,this);
	}
	public void setvalues(String email,String password)
	{
		fbemail.sendKeys(email);
		fbpass.sendKeys(password);
		
	}
	public void login()
	{
		fblogin.click();
	}
	

}
