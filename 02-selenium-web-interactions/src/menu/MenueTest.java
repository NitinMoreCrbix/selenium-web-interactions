package menu;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MenueTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://demoqa.com/menu");
		
		Actions act = new Actions(driver);
		
		List<WebElement> menus = driver.findElements(By.xpath("//*[@id=\"nav\"]"));
		
		for(WebElement e : menus) {
			System.out.println(e.getText());
			act.moveToElement(e).perform();	
			}
		
		WebElement submenu = driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/a"));
		act.moveToElement(submenu).perform();
		
		WebElement submenu1 =driver.findElement(By.xpath("//*[@id=\"nav\"]/li[2]/ul/li[3]/a"));
		act.moveToElement(submenu1).perform();
		
		System.out.println(submenu1.getText());
		
		
		List<WebElement> submenu2 = driver.findElements(By.xpath("//*[@id='nav']/li[2]/ul/li[3]/ul/li"));
		
		for(WebElement e : submenu2) {
			
			System.out.println(e.getText());
		}
	}

}
