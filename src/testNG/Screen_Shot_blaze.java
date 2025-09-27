package testNG;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screen_Shot_blaze {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod()
	public void urlopen()
	{
		dr.get("https://blazedemo.com/register");
	}
	@Test
	public void screenshot() throws Exception
	{
		File src=((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src,new File("C:\\Users\\DELL\\OneDrive\\Desktop\\ScreenshotsSelenium//blaze.png"));
	}
	@Test
	public void text()
	{
		WebElement li = dr.findElement(By.xpath("//*[@id=\"app-navbar-collapse\"]/ul[2]/li[1]/a"));
		String m=li.getText();
		if(m.equals("Login"))
		{
			System.out.println("Test Passeed");
		}
		else
		{
			System.out.println("Test failed");
		}
	}

}
