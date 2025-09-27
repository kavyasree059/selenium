package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fbpage {
	
	WebDriver dr;
	By fbemail=By.id("email");
	By fbpassword=By.id("pass");
	By fblogin=By.name("login");
	
	public Fbpage(WebDriver dr)
	{
		this.dr=dr;
	}
	
	public void setvalues(String email,String password)
	{
		dr.findElement(fbemail).clear();
		dr.findElement(fbemail).sendKeys(email);
		dr.findElement(fbpassword).clear();
		dr.findElement(fbpassword).sendKeys(password);
	}
	public void login()
	{
		dr.findElement(fblogin).click();
	}

}
