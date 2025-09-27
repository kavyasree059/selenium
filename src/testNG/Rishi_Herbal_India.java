package testNG;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Rishi_Herbal_India {
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://rishiherbalindia.linker.store/");
		dr.manage().window().maximize();
	}
	@Test
	public void reglog()
	{
		dr.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		dr.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[4]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"ls-signup-overlay-v1\"]/div/div/div[2]/form/div[1]/input")).sendKeys("abc9@gmail.com");
		dr.findElement(By.xpath("//*[@id=\"ls-signup-overlay-v1\"]/div/div/div[2]/form/div[2]/input")).sendKeys("Ka123456");
		dr.findElement(By.xpath("//*[@id=\"ls-signup-overlay-v1\"]/div/div/div[2]/form/div[3]/label/input")).click();
		dr.findElement(By.xpath("//*[@id=\"ls-signup-overlay-v1\"]/div/div/div[2]/form/button")).click();
		dr.findElement(By.xpath("//*[@id=\"register-model-signin-link\"]")).click();
		//dr.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys("kskavyasree9@gmail.com");
		dr.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys("Ka123456");
		dr.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
		
	}
	@Test
	public void search() 
	{
		dr.findElement(By.xpath("//*[@id=\"search\"]/input")).sendKeys("Herbal Neem Dhoop Stick",Keys.ENTER);
		JavascriptExecutor js=(JavascriptExecutor)dr;
        js.executeScript("arguments[0].scrollIntoView();",dr.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/div[2]/div[2]/ul/li[1]/button/span")));
        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		dr.findElement(By.xpath("/html/body/div[1]/div[3]/div[2]/div/div[3]/div[1]/div/div/div[1]/div/div[2]/div[2]/ul/li[1]/button/span")).click();
		
		//js.executeScript("window.scrollTo(0, 0);");
		//js.executeScript("window.scrollBy(0, -250);");
		

		dr.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"search\"]/input")).sendKeys("Aloe Berry Cream ",Keys.ENTER);
		js.executeScript("arguments[0].scrollIntoView();",dr.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/div[2]/div[2]/ul/li[1]/button/span")));
		dr.findElement(By.xpath("//*[@id=\"content\"]/div[3]/div[1]/div/div/div[1]/div/div[2]/div[2]/ul/li[1]/button/span")).click();
		
		dr.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[1]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[2]/a")).click();
		dr.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[3]/a")).click();
	}
	@Test
	public void scroll() throws Exception
	{
		JavascriptExecutor js=(JavascriptExecutor)dr;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		dr.findElement(By.xpath("/html/body/div/footer/div[1]/div/div[2]/div[2]/div/ul/li[2]/a")).click();
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		WebElement li = dr.findElement(By.xpath("/html/body/div/footer/div[1]/div/div[2]/div[4]/div/ul/li[1]/a"));
		File src=li.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src,new File("C:\\Users\\DELL\\OneDrive\\Desktop\\ScreenshotsSelenium//rishiherbal.png"));
		
		URL ob=new URL("https://rishiherbalindia.linker.store/");
		HttpURLConnection con=(HttpURLConnection)ob.openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		con.connect();
		if(responsecode==200)
		{
			System.out.println("valid");
		}
		else
		{
			System.out.println("invalid");
		}
		
	}

}
