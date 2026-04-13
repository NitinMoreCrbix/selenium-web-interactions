package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclasspgm {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/buttons");
		
		Actions act = new Actions(driver);
		
		WebElement doubleclk = driver.findElement(By.id("doubleClickBtn"));
		
		act.doubleClick(doubleclk).perform();
		
		System.out.println(driver.findElement(By.id("doubleClickMessage")).getText());
		
		WebElement rightclk =driver.findElement(By.id("rightClickBtn"));
		
		act.contextClick(rightclk).perform();
		
		System.out.println(driver.findElement(By.id("rightClickMessage")).getText());
		
		WebElement clkme = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/div[3]/button"));
		
		act.click(clkme).perform();
		
		System.out.println(driver.findElement(By.id("dynamicClickMessage")).getText());
	}
}
