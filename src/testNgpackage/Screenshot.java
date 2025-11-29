package testNgpackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshot {
	ChromeDriver driver;
	
	@BeforeTest
	public void Setup() {
		driver=new ChromeDriver();
			driver.get("file:///C:/Users/user/OneDrive/Desktop/ya.html");
			driver.manage().window().maximize();
	}
			
@Test
public void screeShot() throws IOException {
	File copyy=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(copyy, new File("\"C:\\Users\\user\\OneDrive\\Desktop\\New folder\\scrreensg.png\""));
	{
	
}

			WebElement button=driver.findElement(By.xpath("html/body"));
			File buttonImg=button.getScreenshotAs(OutputType.FILE);
			FileHandler.copy(buttonImg,new File(""));
			
}
}

	

