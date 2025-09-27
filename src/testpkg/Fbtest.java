package testpkg;

import org.testng.annotations.Test;

import base.Baseclass;
import pagepkg.Fbpage;
import utility.Excelutil;

public class Fbtest extends Baseclass{
	
	@Test
	public void verifyLoginWithValidCred()
	{
		Fbpage p1=new Fbpage(dr);
		String xl="C:\\Users\\DELL\\OneDrive\\Desktop\\Kavyasree Luminar\\sample data.xlsx";
		String Sheet="Sheet1";
		int rowCount=Excelutil.getRowCount(xl,Sheet);
		for(int i=1;i<=rowCount;i++)
		{
			String UserName=Excelutil.getCellValue(xl,Sheet,i,0);
			System.out.println("username---" +UserName);
			String Pwd=Excelutil.getCellValue(xl,Sheet,i,1);
			System.out.println("password---"+Pwd);
			p1.setvalues(UserName, Pwd);
			p1.login();
		}
	}


}
