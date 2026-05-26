package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Log;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setUp() {
		Log.info("Starting webdriver...");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Log.info("Navigating to the URL...");
		driver.get("https://admin-demo.nopcommerce.com/login");
	}

	@AfterMethod
	public void Teardown() {
		if (driver != null) {
			Log.info("Closing browser...");
			driver.quit();
		}
	}
}
