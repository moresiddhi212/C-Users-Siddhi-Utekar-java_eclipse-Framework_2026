package com.Resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;

public class Base_Class 
{
	public WebDriver driver;// globally initalize
	public Properties prop;

	public void initalizedriver() throws IOException 
	{
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+" \\src\\main\\java\\data.properties");
		prop = new Properties();
		prop.load(fis);

		String browsername = prop.getProperty("browser");

		if (browsername.equalsIgnoreCase("chrome")) 
		{
			driver = new ChromeDriver();
		} 
		else if (browsername.equalsIgnoreCase("firefox")) 
		{
			driver = new FirefoxDriver();
		} 
		else if (browsername.equalsIgnoreCase("Edge")) 
		{
			driver = new EdgeDriver();
		}

	}

	@BeforeClass
	public void launchbrowser() throws IOException 
	{
		initalizedriver();

		driver.get(prop.getProperty("URL"));
		
		
	}
	
	public String generateRandomEmail()
	{
		return System.currentTimeMillis()+"@gmail.com";
	}
}

