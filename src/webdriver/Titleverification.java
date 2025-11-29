package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Titleverification {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com//");
		String expTitle="Google";
		String actualTitle=driver.getTitle();
	if(expTitle.equalsIgnoreCase(actualTitle))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}
		}

}
