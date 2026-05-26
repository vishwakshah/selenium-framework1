package Challenges;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Challenge3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("incorrectPassword");
		driver.findElement(By.id("submit")).click();
		WebElement error= driver.findElement(By.xpath("//*[@id=\"error\"]"));
		try
		{
		Assert.assertEquals(error.getText(),"Your password is invalid!");
		System.out.println("Pass");
		}
		catch (AssertionError e)
		{
			System.out.println("Fail" + e.getMessage());
		}
		driver.quit();
	}
}
