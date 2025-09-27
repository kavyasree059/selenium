package seleniumpak;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode {
	
	ChromeDriver dr;
	String baseurl="https://www.google.com/";
	@Before
	public void setup()
	{
		dr=new ChromeDriver();
		dr.get(baseurl);
		
	}
	@Test
	public void linkcount() throws Exception
	{
		URL ob=new URL(baseurl);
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
