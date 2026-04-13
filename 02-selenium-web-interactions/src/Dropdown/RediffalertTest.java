package Dropdown;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffalertTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		
		driver.findElement(By.linkText("Sign in")).click();
		
		driver.findElement(By.cssSelector("button[type=\"submit\"][name=\"proceed\"]")).click();
		
		Thread.sleep(3000);
		Alert alt;
//		driver.findElement(By.id("okButton")).click();
		Thread.sleep(5000);
		
		alt = driver.switchTo().alert();
		alt.accept();

	}
}
