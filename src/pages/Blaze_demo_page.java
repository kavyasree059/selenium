package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Blaze_demo_page {
	
	WebDriver dr;
	By name=By.id("name");
	By company=By.id("company");
	By email=By.name("email");
	By password=By.name("password");
	By confpaswd=By.id("password-confirm");
	By register=By.xpath("//*[@id=\"app\"]/div/div/div/div/div[2]/form/div[6]/div/button");
	
	public Blaze_demo_page(WebDriver dr)
	{
		this.dr=dr;
	}
	
	public void setvalues(String bname,String bcompany,String bemail,String bpassword,String bconfpaswd)
	{
		dr.findElement(name).sendKeys(bname);
		dr.findElement(company).sendKeys(bcompany);
		dr.findElement(email).sendKeys(bemail);
		dr.findElement(password).sendKeys(bpassword);
		dr.findElement(confpaswd).sendKeys(bconfpaswd);
	}
	public void register()
	{
		dr.findElement(register).click();
	}

}
