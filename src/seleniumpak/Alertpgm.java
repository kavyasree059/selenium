package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {
	
	ChromeDriver dr;
	
	@Before
	public void set()
	{
		dr=new ChromeDriver();
		dr.get("file:///C:/Users/DELL/OneDrive/Desktop/Kavyasree%20Luminar/java%20file/alert.html");
	}
	@Test
	public void test()
	{
		dr.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=dr.switchTo().alert();
		String text=a.getText();
		String exp="Hello! I am an alert box!!";
		if(text.equals(exp))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		a.accept();
		//dr.switchTo().alert().accept();
		dr.findElement(By.xpath("/html/body/input[2]")).sendKeys("Abc");
		dr.findElement(By.xpath("/html/body/input[3]")).sendKeys("N");
	}

}
