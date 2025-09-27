package seleniumpak;

import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonesite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver dr=new ChromeDriver();
		dr.get("https://www.amazon.in/");
		String actual=dr.getTitle();
		System.out.println(actual);
		String expected="Amazon.in";
		if(actual.equalsIgnoreCase(expected))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		

	}

}
