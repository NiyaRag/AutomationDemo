package testNgpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Indiancofee {
	
	ChromeDriver driver;
	@BeforeMethod
	public void SetUp() {
		driver=new ChromeDriver();
		driver.get("https://www.indiancoffeehouse.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void logo() {
		WebElement logo=driver.findElement(By.xpath(""));
		if(logo.isDisplayed()) {
			System.out.println("Logo  is visible");
		}
		
	}

}
