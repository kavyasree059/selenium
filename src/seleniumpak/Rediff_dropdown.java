package seleniumpak;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff_dropdown {
	
	ChromeDriver dr;
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test()
	{
		WebElement li = dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[1]"));
		Select a=new Select(li);
		a.selectByIndex(4);
		List<WebElement> l = a.getOptions();
		System.out.println(l.size());
		
		li=dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]"));
		Select b=new Select(li);
		b.selectByContainsVisibleText("JAN");
		List<WebElement> m = b.getOptions();
		System.out.println(m.size());
		 
		li=dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]"));
		Select c=new Select(li);
		c.selectByValue("2012"); 
		List<WebElement> n = c.getOptions();
		System.out.println(n.size());
	}

}
