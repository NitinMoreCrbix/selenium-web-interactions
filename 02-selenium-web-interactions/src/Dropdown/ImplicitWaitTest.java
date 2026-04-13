package Dropdown;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitWaitTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		//used implicit wait here
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		driver.get("https://www.google.com");
		
		

		driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div[1]/div[2]/textarea")).sendKeys("careertecha");
		System.out.println("text is assigned to text box");
		
		//fluentwait is used here
		
		FluentWait<WebDriver> wait1 = new FluentWait<WebDriver>(driver);
		
		wait1.withTimeout(Duration.ofSeconds(10))
		.ignoring(NoSuchElementException.class)
		.pollingEvery(Duration.ofMillis(1))
		.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div[1]/div[2]/textarea")));
		
		
		//Explicit wait is used here
			/*	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
				
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div[1]/div[2]/textarea")));*/
				
		//driver.findElement(By.xpath("//*[@id=\"stUuGf\"]/div/div[2]/div/div/div/div[2]/div/promo-button-text[1]/div/div")).click();
		
				driver.findElement(By.xpath("//*[@id=\"jZ2SBf\"]/div[1]/span/b")).click();
 
 			
		
		
		//element.click();
		
		System.out.println("text is selected");
		System.out.println("texxt is clicked");
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER);
		
		
		}

}
