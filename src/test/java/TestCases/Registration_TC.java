package TestCases;

import java.io.IOException;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Resources.Base_Class;
import com.Resources.CommonMethods;
import com.Resources.Constants;

import PageObjectModel.HomePageClass;
import PageObjectModel.RegistrationCLass;

public class Registration_TC extends Base_Class 
{
	public static String RandomEmail="";
	@Test
	public void verifyregistration() throws IOException, InterruptedException 
	{

		HomePageClass hpc = new HomePageClass(driver);
		
		CommonMethods.putExplicitWait(driver, 10, hpc.VerifyMyAccount());
		
		hpc.VerifyMyAccount().click();
		hpc.VerifyRegistration().click();

		RegistrationCLass rop = new RegistrationCLass(driver);
		rop.enterfirstName().sendKeys(Constants.firstName);
		rop.enterlastName().sendKeys(Constants.lastName);
		rop.enterEmail().sendKeys(RandomEmail);
		rop.enterTelephone().sendKeys(Constants.Telephone);
		rop.enterpassword().sendKeys(Constants.Password);
		rop.enterConfirmpassword().sendKeys(Constants.ConfirmPassword);
		rop.selectSubscribe().click();
		rop.selectCheckbox().click();
		rop.selectsubmit().click();
		Thread.sleep(3000);
		
		
		/*
		 * SoftAssert sa = new SoftAssert(); String FirstName = Constants.FirstName;
		 * String LastName = Constants.LastName;
		 * 
		 * AssertJUnit.assertEquals(rop.Capturefirsterrormsg().getText(), FirstName);
		 * AssertJUnit.assertEquals(rop.Capturelasterrormsg().getText(), LastName);
		 * sa.assertAll();
		 */
		
		CommonMethods.HandleAssertions(rop.Capturefirsterrormsg().getText(), Constants.FirstName);
		CommonMethods.HandleAssertions(rop.Capturelasterrormsg().getText(), Constants.LastName);

	}
	
	public String generateRandomEmail()
	{
		return System.currentTimeMillis()+"@gmail.com";
	}

	@Test(enabled = false)
	public void VerifyInvalidRegistrationwithInvalidData()
	{
      RandomEmail=generateRandomEmail();
		RegistrationCLass rop = new RegistrationCLass(driver);

		CommonMethods.putExplicitWait(driver, 10, rop.enterfirstName());
		
		rop.enterfirstName().sendKeys("Siddhi");
		rop.enterlastName().sendKeys("More");
		rop.enterEmail().sendKeys(RandomEmail);
		rop.enterTelephone().sendKeys();
		rop.enterpassword().sendKeys();
		rop.enterConfirmpassword().sendKeys();

		rop.selectSubscribe().click();
		rop.selectCheckbox().click();
		rop.selectsubmit().click();

		System.out.println("Blank field test executed");
		
		/*
		 * SoftAssert sa=new SoftAssert(); String SucessURL=Constants.SucessURL;
		 * sa.assertEquals(driver.getCurrentUrl(), SucessURL); sa.assertAll();
		 */
		
		CommonMethods.HandleAssertions(driver.getCurrentUrl(),Constants.SucessURL);
	}

}
