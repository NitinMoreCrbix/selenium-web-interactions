package Dropdown;

import java.time.Duration
;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alertinselenium {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		driver.get("https://demoqa.com/alerts");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Alert alt;
		
//		driver.findElement(By.id("alertButton")).click();
//		Thread.sleep(5000);
//		
//		alt = driver.switchTo().alert();
//		System.out.println(alt.getText());
//		alt.accept();
		
////		driver.switchTo().defaultContent();
//		Thread.sleep(7000);
//		driver.findElement(By.id("timerAlertButton")).click();
//		Thread.sleep(5000);
//		alt = driver.switchTo().alert();
//		System.out.println(alt.getText());
//		alt.accept();
		
		
//		driver.findElement(By.id("confirmButton")).click();
//		Thread.sleep(5000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
////		wait.until(ExpectedConditions.visibilityOfElementLocated(By))
//		alt=driver.switchTo().alert();
//		System.out.println(alt.getText());
//		alt.dismiss();
//		driver.findElement(By.id("confirmResult")).getText();
	
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", driver.findElement(By.id("promtButton")));
		
		alt=driver.switchTo().alert();
		
		alt.sendKeys("Nitin");
		alt.accept();
		System.out.println(driver.findElement(By.id("promptResult")).getText());
		 
		
			}

}
