package testNG;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Instagram {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.instagram.com/");
	}
	@Test
	public void login()
	{
		dr.findElement(By.xpath("//*[contains(@name,'username')]")).sendKeys("8943210640");
		dr.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[2]/div/label/input")).sendKeys("Kavya@1992");
		dr.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]")).click();
	}
	@Test
	public void display()
	{
		WebElement li = dr.findElement(By.xpath("//*[@id=\"mount_0_0_J7\"]/div/div/div[2]/div/div/div[1]/div[1]/div[2]/div/div/div/div/div[1]/div/div/a/div/div/svg"));
		if(li.isDisplayed())
		{
			System.out.println("Logo Displayed");
		}
		else
		{
			System.out.println("Logo not Displayed");
		}
		
	}
	@Test
	public void links() throws Exception
	{
		URL ob=new URL("https://www.instagram.com/accounts/onetap/?next=%2F");
		HttpURLConnection con=(HttpURLConnection)ob.openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		con.connect();
		List<WebElement> li = dr.findElements(By.tagName("a"));
		for(WebElement s:li)
		{
			if(responsecode==200)
			{
				System.out.println(s.getAttribute("href")+   "    Valid");
			}
			else
			{
				System.out.println("Invalid");
			}
		}
	}
	

}
