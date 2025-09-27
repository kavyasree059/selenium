package testNG;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven1 {
	
	ChromeDriver dr;
	@BeforeTest
	public void setup()
	{
		dr=new ChromeDriver();
	}
	@BeforeMethod
	public void url()
	{
		dr.get("https://www.facebook.com/");
	}
	@Test
	public void main() throws IOException 
	{                                
		File f=new File("C:\\Users\\DELL\\OneDrive\\Desktop\\Kavyasree Luminar\\sample data.xlsx");
		FileInputStream fi=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(fi);
		XSSFSheet sh=wb.getSheet("sheet1");
		System.out.println(sh.getLastRowNum());
		
		for(int i=1;i<=sh.getLastRowNum();i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			System.out.println("UserName=" +username);
			String pswd=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Password" +pswd);
			dr.findElement(By.xpath("//*[@id=\"email\"]")).clear();
			dr.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(username);
			dr.findElement(By.xpath("//*[@id=\"pass\"]")).clear();
			dr.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys(pswd);
			dr.findElement(By.name("login")).click();
			String actual=dr.getTitle();
			System.out.println(actual);
			//String Exp="https://www.facebook.com/";	
			
		}
		}

}
