package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffjunit {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.rediff.com/");
		
	}
	@Test
	public void test()
	{
		String s=dr.getTitle();
		System.out.println(s);
	    String e="Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus";
	    if(s.equals(e))
	    {
	    	System.out.println("Test Passed");
	    }
	    else
	    {
	    	System.out.println("Test Failed");
	    }
	}
	@Test
	public void test2()
	{
		String s=dr.getPageSource();
		String e="Rediffmail";
		if(s.contains(e))
		{
			System.out.println("Test Passed for content");
		}
		else
		{
			System.out.println("Test Failed for content");
		}
	}

}
