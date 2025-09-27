package testNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Date_Picker {
	
	ChromeDriver dr;

	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}    
	@BeforeMethod
	public void url()
	{
		dr.get("https://demo.automationtesting.in/Datepicker.html");
	}
	@Test
	public void test1()
	{
		dr.findElement(By.xpath("//*[@id=\"datepicker1\"]")).click();
		while(true)
		{
			WebElement month = dr.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]"));
			String month1=month.getText();
			if(month1.equals("August"))
			{
				System.out.println(month1); 
				break;
			}
			else
			{
				dr.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			}
		}
     List <WebElement> alldates1 = dr.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement dateelement:alldates1)
		{
			String date=dateelement.getText();
			if(date.equals("22"))
			{
				dateelement.click();
				break;
			}
		}
		
	}

}
