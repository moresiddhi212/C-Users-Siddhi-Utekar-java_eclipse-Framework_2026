package TestCases;

import java.io.IOException;

import org.testng.annotations.Test;

import com.Resources.Base_Class;

import PageObjectModel.HomePageClass;

public class HomePage_TC extends Base_Class
{
	@Test
	public void HomePg_TC() throws IOException
	{
		
		
		HomePageClass hpc=new HomePageClass(driver);
		hpc.VerifyMyAccount().click();
		hpc.VerifyRegistration().click();
		hpc.verifyLogin().click();
		
	}
}
