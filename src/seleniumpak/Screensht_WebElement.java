package seleniumpak;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screensht_WebElement {
	ChromeDriver dr;
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test() throws Exception
	{
		WebElement li = dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[1]"));
		File src=li.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src,new File(".//screenshot//rediff.png"));
		
	}

}
