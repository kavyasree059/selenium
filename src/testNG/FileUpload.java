package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://demo.guru99.com/test/upload/");
	}
	@Test
	public void test1()
	{
		dr.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\DELL\\OneDrive\\Desktop\\Kavyasree Luminar\\Sample test file.pdf");
		dr.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
	}

}
