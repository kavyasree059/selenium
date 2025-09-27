package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwagPage {
	
	WebDriver dr;
	By susername=By.id("user-name");
	By spassword=By.id("password");
	By slogin=By.id("login-button");
	
	public SwagPage(WebDriver dr)
	{
		this.dr=dr;
	}
	
	public void setvalues(String username,String password)
	{
		dr.findElement(susername).clear();
		dr.findElement(susername).sendKeys(username);
		dr.findElement(spassword).clear();
		dr.findElement(spassword).sendKeys(password);
		
	}
	public void login()
	{
		dr.findElement(slogin).click();
	}

}
