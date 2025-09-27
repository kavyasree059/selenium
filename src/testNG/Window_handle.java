package testNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_handle {
	
	WebDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://demo.guru99.com/popup.php");
	}
	@Test
	public void test1()
	{
		String parentWindow=dr.getWindowHandle();
		dr.findElement(By.xpath("/html/body/p[1]/a")).click();
		Set<String> childwindow = dr.getWindowHandles();
		for(String handle:childwindow)
		{
			System.out.println(handle);
			if(!handle.equalsIgnoreCase(parentWindow))
			{
				dr.switchTo().window(handle);
				dr.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc@gmail.com");
				dr.findElement(By.xpath("/html/body/form/table/tbody/tr[6]/td[2]/input")).click();
				dr.close();
			}
			dr.switchTo().window(parentWindow);
		}
	}

}
