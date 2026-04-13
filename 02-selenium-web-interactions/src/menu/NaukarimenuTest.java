package menu;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NaukarimenuTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.naukri.com/selenium-jobs?k=selenium&nignbevent_src=jobsearchDeskGNB");
		Actions act = new Actions(driver);
		
		//first element
		driver.findElement(By.xpath("//*[@id=\"listContainer\"]/div[2]/div/div[1]/div/div[1]/h2/a")).click();
		
		
//		driver.switchTo().window(win2);
		System.out.println(driver.getTitle());
		
//		driver.switchTo().window(win1);
		
//		driver.findElement(null)
		
		//second element
		
		
		driver.findElement(By.xpath("//*[@id=\"listContainer\"]/div[2]/div/div[2]/div/div[1]/h2/a")).click();
		
		Set<String> windows1 = driver.getWindowHandles();
		Iterator<String> itr1 = windows1.iterator();
		
		String win1 = itr1.next();
		String win2 = itr1.next();
		
		String win3 = itr1.next();
		String win4 = itr1.next();
		
		driver.switchTo().window(win4);
		System.out.println(driver.getTitle());

		
		//third element
		Thread.sleep(2000);
		
		driver.switchTo().window(win4);
		
		driver.findElement(By.xpath("//*[@id=\"listContainer\"]/div[2]/div/div[3]/div/div[1]/h2/a")).click();
		
		Set<String> windows2 = driver.getWindowHandles();
		Iterator<String> itr2 = windows2.iterator();
		
		String win5 = itr2.next();
		String win6 = itr2.next();
		
		driver.switchTo().window(win6);
		System.out.println(driver.getTitle());
		
		
		

	}

}
