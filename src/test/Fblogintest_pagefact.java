package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.Fblogin_pagefactory;

public class Fblogintest_pagefact {

	WebDriver dr;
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
	public void test1()
	{
		Fblogin_pagefactory  ob=new Fblogin_pagefactory (dr);
		ob.setvalues("qsd","qa12");
		ob.login();
	}
}
