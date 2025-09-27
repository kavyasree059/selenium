package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_xpath {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://register.rediff.com/register/register.php?FormName=user_details");
		dr.manage().window().maximize();
	}
	@Test
	public void test()
	{
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[2]/input")).sendKeys("anu");
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[3]/div/input")).sendKeys("anu@gmail.com");
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[6]/div/span")).click();
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[6]/div/input")).sendKeys("a123");
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[7]/div/span")).click();
		dr.findElement(By.xpath("//*[@name='register_mail']/div/div[7]/div/input")).sendKeys("a123");
		//dr.findElement(By.xpath("//*[@id='toggle-retype-password']/div/select")).click();
		dr.findElement(By.xpath("//*[@id='div_altemail']/div/div/input")).sendKeys("ann@gmail.com");
	}

}
