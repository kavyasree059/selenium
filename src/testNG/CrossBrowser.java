package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser {
	
	WebDriver d;
	@Parameters("browser")
	@BeforeTest
	public void begin(String browser)
	{
		if(browser.equalsIgnoreCase("edge"))
		{
			d=new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("chrome"))
		{
			d=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			d=new FirefoxDriver();
		}
	}
	@Test
	public void test()
	{
		d.get("https://www.facebook.com/");
	}

}
