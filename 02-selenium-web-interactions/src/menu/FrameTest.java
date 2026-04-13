package menu;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.get("https://docs.oracle.com/javase/7/docs/api/");
		
		WebElement frame1 = driver.findElement(By.name("classFrame"));
		
		List<WebElement> ele = driver.switchTo().frame(frame1).findElements(By.tagName("a"));
		
		for(int i=0; i<ele.size(); i++) {
			System.out.println(ele.get(i).getText());
		}
//		Thread.sleep(5000);
//		driver.switchTo().frame(frame1);
		
		driver.findElement(By.xpath("/html/body/div[2]/ul[2]/li[2]/a")).click();
		
//		driver.switchTo().parentFrame();
		
		driver.navigate().back();
//		driver.switchTo().parentFrame();
		WebElement frame2 = driver.findElement(By.name("packageFrame"));
		
		List<WebElement> ele1 = driver.switchTo().frame(frame2).findElements(By.tagName("a"));
		
		for(int i=0; i<5; i++) {
			System.out.println(ele1.get(i).getText());
			
		
		}
	}

}
