package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains_fb {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.facebook.com/");
	}
	
	@Test
	public void test()
	{
		dr.findElement(By.xpath("//input[@id='email']")).sendKeys("asc@gmail.com");
		dr.findElement(By.xpath("//*[@id='pass']")).sendKeys("qq");
		dr.findElement(By.xpath("//*[contains(@id,'u_0_5')]")).click();
	}
	

}
