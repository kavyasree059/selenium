package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Keyboard {
	
	ChromeDriver dr;
	
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void copypaste()
	{
		 WebElement fullname = dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		 fullname.sendKeys("abc");
		 WebElement rediff = dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input"));
		 Actions act=new Actions(dr);
		 act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		 act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		 act.keyDown(rediff,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		 act.perform();
	}

}
