package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelements {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.google.com");
	}
	@Test
	public void test()
	{
		dr.findElement(By.name("q")).sendKeys("selenium",Keys.ENTER);
		//dr.findElement(By.name("btnK")).click();
		
	}

}
