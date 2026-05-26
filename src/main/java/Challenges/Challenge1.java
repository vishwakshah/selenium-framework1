package Challenges;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Challenge1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();		
		WebElement msg=	driver.findElement(By.xpath("//*[@id='loop-container']/div/article/div[2]/p[1]/strong"));
		
		try
		{
		Assert.assertEquals(msg.getText(), "Congratulations student. You successfully logged in!");
		System.out.println("Pass");	
		}
		catch (AssertionError e)
		{
			System.out.println("fail" + e.getMessage());	
		}
		driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
		driver.quit();
	}

}
