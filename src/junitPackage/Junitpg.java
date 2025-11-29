package junitPackage;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Junitpg {
	ChromeDriver driver;
	@Before
	public void Setup() {
	driver=new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	}
	@Test
	public void Titleverification() {
		String expTitle="Google";
		String actTitle=driver.getTitle();
		if(expTitle.equalsIgnoreCase(expTitle)) {
			System.out.println("passed");
		}
		else
		{
			System.out.println("failed");
		}
	}
	@After
	public void TearDown() {

	}

}
