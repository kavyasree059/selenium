package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.Fbloginpage;

public class Fblogin_test {
	WebDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
		
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.facebook.com/");
	}
	@Test
	public void test1()
	{
		Fbloginpage ob=new Fbloginpage(dr);
		ob.setvalues("abc","abc123");
		ob.login();
	}

}
