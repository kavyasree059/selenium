package seleniumpak;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tagname_links {
	
	ChromeDriver dr;
	
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.google.com/");
	}
	@Test
	public void test()
	{
		List<WebElement> li = dr.findElements(By.tagName("a"));
		System.out.println(li.size());
	    for (WebElement s:li)
	    {
	       String m=s.getAttribute("href");
	       //System.out.print(m);
	       String text=s.getText();
	       //System.out.println(" "+text);
	       System.out.println(text+"----------"+m);
	    }
	}

}
