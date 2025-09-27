package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_parent_child {
	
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
		dr.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[6]/div/a")).click();
	}

}
