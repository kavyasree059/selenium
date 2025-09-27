package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {
	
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
		dr.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div/div[1]/form/div[1]/div[1]/input")).sendKeys("abc");
		dr.findElement(By.xpath("//input[@name='pass']")).sendKeys("ab1234");
		dr.findElement(By.xpath("//button[@name='login']")).click();
	}

}
