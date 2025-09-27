package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatore_blazesite {
	
	ChromeDriver dr;
	
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://blazedemo.com/register");
	}
	@Test
	public void test()
	{
		dr.findElement(By.name("name")).sendKeys("Anu");
		dr.findElement(By.id("company")).sendKeys("ADD");
		dr.findElement(By.name("email")).sendKeys("anu@gmail.com");
		dr.findElement(By.id("password")).sendKeys("anu12");
		dr.findElement(By.name("password_confirmation")).sendKeys("anu12");
	}

}
