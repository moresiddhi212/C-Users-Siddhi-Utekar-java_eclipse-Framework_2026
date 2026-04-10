package TestCases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.Resources.Base_Class;

import PageObjectModel.HomePageClass;
import PageObjectModel.LoginClass;

public class Login_TC extends Base_Class {
	@Test
	public void Invalidloginpage() throws IOException {
		HomePageClass hpc = new HomePageClass(driver);
		hpc.VerifyMyAccount().click();
		hpc.verifyLogin().click();

		LoginClass lc = new LoginClass(driver);
		lc.VerifyByEmail().sendKeys(Registration_TC.RandomEmail);
		lc.VerifyByPwd().sendKeys("test");
		lc.VerifyLogin().click();

	}

}
