package testNG;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Right_Double_click {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://demo.guru99.com/test/simple_context_menu.html");
	}
	@Test
	public void test1()
	{
		WebElement right = dr.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act=new Actions(dr);
		act.contextClick(right);
		act.perform();
		WebElement edit = dr.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
		edit.click();
		Alert a=dr.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		WebElement doub = dr.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(doub);
		act.perform();
		Alert al=dr.switchTo().alert();
		System.out.println(al.getText());
		al.accept();
	}

}
