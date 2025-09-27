package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Mousehover {
	
	FirefoxDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new FirefoxDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.ebay.com/");
	}
	@Test
	public void test1()
	{
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		WebElement li = dr.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
		Actions a=new Actions(dr);
		a.moveToElement(li);
		a.perform();
		
		//WebDriverWait wait=new WebDriverWait(dr,Duration.ofSeconds(30));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")));
		dr.findElement(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")).click();
		
		
	}

}
