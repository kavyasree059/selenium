package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Drag {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://demoqa.com/droppable");
	}
	@Test
	public void testdrag()
	{
		WebElement drag = dr.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement drop = dr.findElement(By.xpath("//*[@id=\"droppable\"]"));
		Actions act=new Actions(dr);
		act.dragAndDrop(drag, drop);
		act.perform();
		String s=drop.getText();
		if(s.equals("Dropped!"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		
	}

}
