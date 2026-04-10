package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCart {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=common/home");

		// 1-search iphone

		WebElement Search = driver.findElement(By.xpath("//input[@name='search']"));
		Search.sendKeys("iphone");
		driver.findElement(By.xpath("(//button[@type='button'])[4]")).click();

		// 2-capture the iphone price and store it in one varaible --A

//		WebElement Name = driver.findElement(By.xpath("(//a[contains(text(),'iPhone')])[2]"));
//		System.out.println(Name.getText());

		WebElement A = driver.findElement(By.xpath("//p[@class='price']"));
		String Iphoneprice =A.getText().split("\n")[0];
		Iphoneprice=Iphoneprice.replace("$", "").trim();
		double Price1=Double.parseDouble(Iphoneprice);
		
		
		

		// 3. click on add to cart

		driver.findElement(By.xpath("(//button[@type='button'])[10]")).click();

		Thread.sleep(3000);

		// 4.Search samsung

		Search = driver.findElement(By.xpath("//input[@name='search']"));
		Search.clear();
		Search.sendKeys("samsung");
		driver.findElement(By.xpath("(//button[@type='button'])[4]")).click();

		// 5.Capture the samsung galaxy tab price store it in one variable --> B

//		WebElement TabName = driver.findElement(By.xpath("//a[contains(text(),'Samsung Galaxy Tab 10.1')]"));
//		System.out.println(TabName.getText());

		WebElement B = driver.findElement(By.xpath("(//p[@class='price'])[2]"));
		String SamsungPrice =B.getText().split("\n")[0];
		SamsungPrice=SamsungPrice.replace("$", "").trim();
		double Price2=Double.parseDouble(SamsungPrice);
		
	
		// 6.click on add to cart

		driver.findElement(By.xpath("(//button[@type='button'])[13]")).click();

		// 7.Add the two product price --> price1+price2=total

		double total = Price1 + Price2;
		System.out.println("Total Price: " + total);
		Thread.sleep(5000);

		//8.Click on cart
		
		driver.findElement(By.xpath("//span[@id='cart-total']")).click();
		
		//9.Capture the total from cart section and store in one varaible--> D
		
			
		WebElement Total=driver.findElement(By.xpath("(//td[@class='text-right'])[11]"));
		System.out.println(Total.getText());
		
		
		
		
		
		
		driver.quit();
	}
}
