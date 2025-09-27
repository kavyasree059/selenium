package seleniumpak;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode_link_usingmethod {
	
	ChromeDriver dr;
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("https://www.google.com/");
	}
	@Test
	public void linkcount()
	{
		List<WebElement> li = dr.findElements(By.tagName("a"));
		for(WebElement s:li)
		{
			String link=s.getAttribute("href");
			verify(link);
		}
	}
	public void verify(String link)
	{
		try
		{
			URL ob=new URL(link);
			HttpURLConnection con=(HttpURLConnection)ob.openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("valid---"+link);
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println("broken link---"+link);
			}
			else
			{
				System.out.println("Other response code");
			}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

}
