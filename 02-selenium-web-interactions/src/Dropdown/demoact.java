package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demoact {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/buttons");
		
		Actions act = new Actions(driver);
	
		Thread.sleep(3000);
		WebElement doubleclk = driver.findElement(By.id("doubleClickBtn"));
		
		act.doubleClick(doubleclk).perform();
		
		System.out.println(driver.findElement(By.id("doubleClickMessage")).getText());
		
	}

}
