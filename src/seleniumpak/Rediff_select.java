package seleniumpak;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_select {
	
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
		WebElement li = dr.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
		if(li.isDisplayed())
		{
			System.out.println("The logo Displayed Correctly");
		}
		else
		{
			System.out.println("The logo is not Displayed");
		}
		li=dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
		if(li.isSelected())
		{
			System.out.println("Gender Selected is Male");
		}
		else
		{
			System.out.println("Gender Selected is Female");
		}
		li=dr.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[15]/div/input"));
		if(li.isSelected())
		{
			System.out.println("Check box is Checked");
		}
		else
		{
			System.out.println("Check box is Un Checked");
		}
	}

}
