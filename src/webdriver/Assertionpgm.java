package webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionpgm {
	ChromeDriver driver;
	@BeforeTest
	public void Setup() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
	}
		
		@Test
		public void verifyTitle() {
		
			String actTitle=driver.getTitle();
			System.out.println(actTitle);
			String expectTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
			Assert.assertEquals(actTitle,expectTitle);
			System.out.println("passed");
			
		}
		@Test
		public void logoverify() {
			boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]/g/path[2]")).isDisplayed();
			Assert.assertTrue(logo);
			
		}
	}


