package menu;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowTest {

			public static void main(String[] args) throws InterruptedException {
				WebDriver driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				driver.manage().window().maximize();
				
				driver.get("https://www.naukri.com/selenium-jobs?k=selenium&nignbevent_src=jobsearchDeskGNB");
				
				Actions act = new Actions(driver);

				
				driver.findElement(By.xpath("//*[@id=\"listContainer\"]/div[2]/div/div[1]/div/div[1]/h2/a")).click();
				
				
//				Set<String> winHandles = driver.getWindowHandles(); 
//				ArrayList<String> winIds = new ArrayList<>(winHandles); 
				
				ArrayList<String> winIds = new ArrayList<>(driver.getWindowHandles());

				// Switch to second window
				
				driver.switchTo().window(winIds.get(1));
				Thread.sleep(2000);
				System.out.println("Second window title: " + driver.getTitle());
				
				// Switch back to first window
				driver.switchTo().window(winIds.get(0));
				System.out.println("First window title: " + driver.getTitle());
				
				driver.switchTo().window(winIds.get(0));

				driver.findElement(By.xpath("//*[@id=\"listContainer\"]/div[2]/div/div[2]/div/div[1]/h2/a")).click();
				
				ArrayList<String> winIds1 =new ArrayList<>(driver.getWindowHandles());
				
				
				driver.switchTo().window(winIds1.get(0));
				
				
				Thread.sleep(2000);
				System.out.println("third window title: "+ driver.getTitle());
				
				driver.switchTo().window(winIds1.get(1)).close();
				
				System.out.println("next window:"+driver.getTitle());
				
				driver.switchTo().window(winIds1.get(2)).close();
				
				System.out.println("next window is: "+driver.getTitle());
				
//				driver.quit();
				
		
	}

}
