package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Amazone {
	
	ChromeDriver dr;
	
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.amazon.in/");
		dr.manage().window().maximize();
	}
	@Test
	public void test() throws InterruptedException
	{
		Thread.sleep(10);
		dr.navigate().refresh();
		dr.findElement(By.xpath("//input[@name='field-keywords']")).sendKeys("Mobiles",Keys.ENTER);
		dr.findElement(By.xpath("//span[@id='nav-cart-count']")).click();
		dr.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']")).click();
		dr.findElement(By.xpath("//input[@id='ap_email_login']")).sendKeys("12@gmail.com");
		//dr.findElement(By.xpath("//input[@class='a-button-input']")).click();
		dr.findElement(By.xpath("//span[@id='continue']")).click();
		dr.navigate().back();
		dr.navigate().back();
		dr.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[3]/div/a")).click();
		dr.findElement(By.xpath("//a[@id='nav-hamburger-menu']")).click();
		}
	

}
