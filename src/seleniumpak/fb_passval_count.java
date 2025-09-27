package seleniumpak;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class fb_passval_count {
	
	ChromeDriver dr;
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("https://www.facebook.com/r.php?entry_point=login");
	}
	@Test
	public void test()
	{
		WebElement li = dr.findElement(By.xpath("//*[@id=\"day\"]"));
		Select a=new Select(li);
		a.selectByIndex(3);
		List<WebElement> l = a.getOptions();
		System.out.println(l.size());
		
		li=dr.findElement(By.xpath("//*[@id=\"month\"]"));
		Select b=new Select(li);
		b.selectByValue("2");
		List<WebElement> m = b.getOptions();
		System.out.println(m.size());
		
		li=dr.findElement(By.xpath("//*[@id=\"year\"]"));
		Select c=new Select(li);
		c.selectByVisibleText("2022");
		List<WebElement> n = c.getOptions();
		System.out.println(n.size());
	}

}
