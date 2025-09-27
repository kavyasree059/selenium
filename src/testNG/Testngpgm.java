package testNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngpgm {
@BeforeTest
public void set()
{
	System.out.println("Open browser");
}
  @BeforeMethod
  public void urlopen()
  {
	  System.out.println("Open url");
  }
  
  @Test(priority=2,dependsOnMethods= {"test4"})
  public void test1()
  {
	  System.out.println("Test1");
  }
  
  @Test (priority=1,invocationCount=3)
  public void test2()
  {
	  System.out.println("Test2");
  }
  @Test(priority=3,enabled=false)
  public void test3()
  {
	  System.out.println("Test3");
  }
  @Test
  public void test4()
  {
	  System.out.println("Test4");
  }
  @AfterMethod
  public void end()
  {
	  System.out.println("Report generated");
  }
  @AfterTest
  public void ends()
  {
	  System.out.println("Browser Closed");
  }

}
