package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TutorialspointDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

//		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		try {
			driver.get("https://www.tutorialspoint.com/");
			Thread.sleep(10000);
			driver.findElement(By.xpath("//input[@type=\"text\" and  @placeholder=\"Search your favourite tutorials ...\" and @aria-label=\"Search\"]")).sendKeys("Java Interview Questions",Keys.ENTER);
			System.out.print("search is done!");
		}
		catch(Exception e){
			System.out.println("page load took to long time for search");
		}
		finally {
			
		    driver.quit();		
		    }
	}
}
