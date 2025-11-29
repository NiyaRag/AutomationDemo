package testNgpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewFileupload {
	ChromeDriver driver;
	
	@BeforeTest
	public void Setup() {
		driver=new ChromeDriver();
	}
		
		@Test
		public void file() throws InterruptedException {
			driver.get("https://demo.guru99.com/test/upload/");
			driver.manage().window().maximize();
			driver.findElement(By.xpath("//input[@name=\"uploadfile_0\"]")).click();
			Thread.sleep(2000);
			fileUpload("\"C:\\Users\\user\\Downloads\\TOOLMATE(team).pdf\"");
			driver.findElement(By.xpath(""));
		}

		private void fileUpload(String string) {
			// TODO Auto-generated method stub
			
		}
		
			
		
		
		
	}
	


