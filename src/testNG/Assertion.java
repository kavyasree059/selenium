package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



public class Assertion {
	
	ChromeDriver dr;

	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.flipkart.com/");
	}
	@Test
	public void test1()
	{
		dr.manage().window().maximize();
		dr.findElement(By.name("q")).sendKeys("mobile phones",Keys.ENTER);
	   String Actual =dr.getTitle();
	   System.out.println(Actual);
	   String Expected="Mobile Phones- Buy Products Online at Best Price in India - All Categories | Flipkart.com";
	   Assert.assertEquals(Actual, Expected);
	   JavascriptExecutor js=(JavascriptExecutor)dr;
	  // dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	   dr.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[1]")).click();
	   js.executeScript("arguments[0].scrollIntoView();",dr.findElement(By.xpath("//*[@id=\\\"container\\\"]/div/div[3]/div[1]/div[1]/div[2]/div/ul/li[1]/button/svg/path[1]")));
	   dr.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[1]/div[2]/div/ul/li[1]/button/svg/path[1]")).click();
	   dr.findElement(By.xpath("//*[@id=\"container\"]/div/div[2]/div/div/div[1]/div/div[3]/div/div[2]/div[2]/div[2]")).click();
	   dr.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div[3]/div/div[1]")).click();
	}
		

}
