package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fbloginpage {
	
	WebDriver dr;
	By fbemail=By.id("email");
	By fbpaswd=By.id("pass");
	By fblogin=By.name("login");
	
	public Fbloginpage(WebDriver dr)
	{
		this.dr=dr;
	}
	
	public void setvalues(String email,String password)
	{
		dr.findElement(fbemail).sendKeys(email);
		dr.findElement(fbpaswd).sendKeys(password);
	}
	public void login()
	{
		dr.findElement(fblogin).click();
	}
}
