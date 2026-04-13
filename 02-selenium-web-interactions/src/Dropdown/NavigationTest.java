package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NavigationTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.rediff.com/");

		driver.findElement(By.linkText("Create Account")).click();
		
		driver.navigate().back();
		
		driver.navigate().forward();
		
		driver.navigate().refresh();
		
		driver.navigate().to("https://www.amazon.com/");
		
		driver.navigate().back();
		
		String title = driver.getTitle();
		System.out.println("title: "+title);
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("currentUrl: "+currentUrl);
	}
}
