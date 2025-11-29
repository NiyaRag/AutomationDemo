package testNgpackage;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven {
	ChromeDriver driver;
	@BeforeTest
	public void Setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test
	public void datadriven() throws IOException {
		driver.get("https://www.facebook.com/");
		FileInputStream file=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\Book2.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sht=wb.getSheet("Sheet1");
		int rowCnt=sht.getLastRowNum();
		
		for(int i=1; i<=rowCnt;i++);
		{

			int i = 0;
			String userName=sht.getRow(i).getCell(0).getStringCellValue();
			System.out.println("Use name :"+userName);
			String password=sht.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Password:"+password);
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(userName);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(password);
			driver.findElement(By.name("login")).click();		
		}
		
	}

}
