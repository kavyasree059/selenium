package seleniumpak;

import org.openqa.selenium.chrome.ChromeDriver;

public class ContentVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver dr=new ChromeDriver();
		dr.get("https://www.google.com");
		String s=dr.getPageSource();
		if(s.contains("Gmail"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}

	}

}
