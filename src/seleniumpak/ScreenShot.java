package seleniumpak;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShot {
	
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
		File src=((TakesScreenshot)dr).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src,new File("C:\\Users\\DELL\\OneDrive\\Desktop\\ScreenshotsSelenium//rediff.png"));

	}
}
