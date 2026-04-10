package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginClass
{
public WebDriver driver;

private By EmailID = By.xpath("//input[@id='input-email']");
private By Pwd = By.xpath("//input[@id='input-password']");
private By ClickOnLogin=By.xpath("//input[@value='Login']");


public LoginClass(WebDriver driver2) 
{
	// TODO Auto-generated constructor stub
	this.driver=driver2;
}

public WebElement VerifyByEmail()
{
	return driver.findElement(EmailID);
}

public WebElement VerifyByPwd()
{
	return driver.findElement(Pwd);
}

public WebElement VerifyLogin()
{
	return driver.findElement(ClickOnLogin);
}
}
