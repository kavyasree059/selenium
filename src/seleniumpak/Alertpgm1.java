package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm1 {
	
	ChromeDriver dr;
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("https://the-internet.herokuapp.com/javascript_alerts");
	}
	@Test
	public void test()
	{
		dr.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
		Alert a=dr.switchTo().alert();
		String text1=a.getText();
		System.out.println(text1);
		String exp1="I am a JS Alert";
		if(text1.equals(exp1))
		{
			System.out.println("Test Passed for 1st text box");
		}
		else
		{
			System.out.println("Test Failed for 1st text box");
		}
		a.accept();
		dr.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		String text2=a.getText();
		System.out.println(text2);
		String exp2="I am a JS Confirm";
		if(text2.equals(exp2))
		{
			System.out.println("Test Passed for 2nd text box");
		}
		else
		{
			System.out.println("Test Failed for 2nd text box");
		}
		a.dismiss();
		dr.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
		a.sendKeys("abc"); 
		a.accept();
	}

}
