package seleniumpak;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode_linkcount {
	
	ChromeDriver dr;
	String baseurl="https://www.google.com/";
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get(baseurl);
	}
	@Test
	public void test() throws Exception
	{
		URL ob=new URL(baseurl);
		HttpURLConnection con=(HttpURLConnection)ob.openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		con.connect();
		List<WebElement> li = dr.findElements(By.tagName("a"));
		System.out.println(li.size());
	    for (WebElement s:li)
	    {
	       String m=s.getAttribute("href");
	       String text=s.getText();
	       if(responsecode==200)
			{
				System.out.print("valid"+" ");
			}
			else
			{
				System.out.print("invalid"+" ");
			}

	       System.out.println(text+"----------"+m);
	    }
	}

}
