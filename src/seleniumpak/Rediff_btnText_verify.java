package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_btnText_verify {
	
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
       WebElement li = dr.findElement(By.xpath("//*[@id=\"Register\"]"));
      String m=li.getAttribute("value");
      String exp="Create my account";
      if(m.equals(exp))
      {
    	  System.out.println("Test Passed");
      }
      else
      {
    	  System.out.println("Test Failed");
      }
    	   
	}

}
