package seleniumpak;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit {
	
	ChromeDriver dr;
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get("https://www.google.com");
	}
	@Test
	public void test()
	{
		String s=dr.getTitle();
		String e="Google";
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
	public void abc()
	{
		String s=dr.getPageSource();
		if(s.contains("gmail"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
			
		}
	}
	/*@After
	public void close()
	{
		dr.close();
	}*/

}
