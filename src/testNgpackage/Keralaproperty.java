package testNgpackage;

import org.junit.Before;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty {
	ChromeDriver driver;
	@Before
	public void Setup() {
	driver=new ChromeDriver();
	driver.get("https://keralaproperty.in/");
	}

}
