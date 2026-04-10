package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.Resources.Base_Class;

public class HomePageClass extends Base_Class 
{
	public WebDriver driver;

	private By MyAccount = By.xpath("//i[@class='fa fa-user']");
	private By Registration = By.xpath("(//a[contains(text(),'Register')])[1]");
	private By Login = By.xpath("(//a[contains(text(),'Login')])[1]");

	public HomePageClass(WebDriver driver2) 
	{
		// TODO Auto-generated constructor stub
		this.driver = driver2;
	}

	public WebElement VerifyMyAccount() 
	{
		return driver.findElement(MyAccount);
	}

	public WebElement VerifyRegistration() 
	{
		return driver.findElement(Registration);
	}

	public WebElement verifyLogin() 
	{
		return driver.findElement(Login);
	}
}
