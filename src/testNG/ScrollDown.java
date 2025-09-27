package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScrollDown {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.amazon.in/");
	}
	@Test
	public void test1()
	{
		JavascriptExecutor js=(JavascriptExecutor)dr;
		//js.executeScript("window.scrollBy(0,1000)","");
		//dr.findElement(By.xpath("//*[@id=\"navFooter\"]/div[5]/ul/li[2]/a")).click();
		//js.executeScript("arguments[0].scrollIntoView();",dr.findElement(By.xpath("//*[@id=\"navFooter\"]/div[5]/ul/li[2]/a")));
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}

}
