package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.Blaze_demo_page;

public class Blazetest {
	
	WebDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
		
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://blazedemo.com/register");
	}
	@Test
	public void test1()
	{
		Blaze_demo_page ob=new Blaze_demo_page(dr);
		ob.setvalues("abc","abccompany","abc@gmail.com","abc12","abc12");
		ob.register();
	}


}
