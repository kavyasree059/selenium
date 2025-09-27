package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Notification {
	
	WebDriver dr;
	@BeforeTest
	public void setup()
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--disable-notifications");
		dr=new ChromeDriver(options);
		dr.manage().window().maximize();
	}
	@Test
	public void url()
	{
		dr.get("https://www.justdial.com/");
	}

}
