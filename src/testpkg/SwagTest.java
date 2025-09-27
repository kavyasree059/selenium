package testpkg;

import org.testng.annotations.Test;

import base.SwagBase;
import pagepkg.SwagPage;
import utility.Excelutil;

public class SwagTest extends SwagBase{
	
	@Test
	public void Swaglog()
	{
		SwagPage p1=new SwagPage(dr);
		String xl="C:\\Users\\DELL\\OneDrive\\Desktop\\Kavyasree Luminar\\sample data.xlsx";
		String Sheet="Sheet1";
		int rowcount=Excelutil.getRowCount(xl, Sheet);
		
		for(int i=1;i<=rowcount;i++)
		{
			String Username=Excelutil.getCellValue(xl, Sheet, i, 0);
			System.out.println("UserName is  "+Username);
			String Password=Excelutil.getCellValue(xl, Sheet,i, 1);
			System.out.println("Password is  "+Password);
			p1.setvalues(Username, Password);
			p1.login();
		}
	}

}
