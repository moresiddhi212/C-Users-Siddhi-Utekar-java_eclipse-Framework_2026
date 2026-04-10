package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegistrationCLass 
{
	public WebDriver driver;

	private By firstName = By.xpath("//input[@name='firstname']");
	private By lastName = By.xpath("//input[@name='lastname']");
	private By emailid = By.xpath("//input[@id='input-email']");
	private By Telephone = By.xpath("//input[@id='input-telephone']");
	private By Password = By.xpath("//input[@id='input-password']");
	private By ConfirmPassword = By.xpath("//input[@id='input-confirm']");
	private By Subscribe = By.xpath("(//input[@name='newsletter'])[1]");
	private By checkbox = By.xpath("//input[@name='agree']");
	private By submit = By.xpath("//input[@type='submit']");
	private By FirstNameErrorMsg = By.xpath("");
	private By LastNameErrorMsg = By.xpath("");

	public RegistrationCLass(WebDriver driver2)
	{
		// TODO Auto-generated constructor stub
		this.driver = driver2;
	}

	public WebElement enterfirstName()
	{

		return driver.findElement(firstName);
	}

	public WebElement enterlastName()
	{

		return driver.findElement(lastName);
	}

	public WebElement enterEmail()
	{

		return driver.findElement(emailid);
	}

	public WebElement enterTelephone()
	{
		return driver.findElement(Telephone);
	}

	public WebElement enterpassword()
	{
		return driver.findElement(Password);
	}

	public WebElement enterConfirmpassword()
	{
		return driver.findElement(ConfirmPassword);
	}

	public WebElement selectSubscribe()
	{
		return driver.findElement(Subscribe);
	}

	public WebElement selectCheckbox()
	{
		return driver.findElement(checkbox);
	}

	public WebElement selectsubmit()
	{
		return driver.findElement(submit);
	}

	public WebElement Capturefirsterrormsg()
	{
		return driver.findElement(FirstNameErrorMsg);
	}

	public WebElement Capturelasterrormsg() 
	{
		return driver.findElement(LastNameErrorMsg);
	}
}
