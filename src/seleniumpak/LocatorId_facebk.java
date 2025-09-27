package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorId_facebk {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.facebook.com");
	}
	
	@Test
	public void test()
	{
		dr.findElement(By.id("email")).sendKeys("kskavyasree9@gmail.com");
		dr.findElement(By.id("pass")).sendKeys("a");
		dr.findElement(By.name("login")).click();
	}

}
