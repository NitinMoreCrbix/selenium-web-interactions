package Dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowHandlingTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.citigroup.com/");

		driver.findElement(By.xpath("//*[@id=\"onetrust-close-btn-container\"]/button")).click();

		Thread.sleep(5000);
		WebElement mmenu = driver.findElement(By.xpath("/html/body/div[3]/div[2]/div/div/div/div"));
		Actions act = new Actions(driver);
		//for (WebElement m1 : mmenu) {
			System.out.println(mmenu.getText());

			System.out.println("mmenu forloop first menu got");

			//if (m1.getText().trim().equals("My Account")) {

				act.moveToElement(mmenu).perform();

				Thread.sleep(1000);
				System.out.println("m1 perform");
				
			/*	List<WebElement> submenus = driver
						.findElements(By.xpath("/html/body/div[3]/div[2]/div/div/div/div/div[8]"));
				
				System.out.println("after list of submenus");
				
				for (WebElement m : submenus) {
					if (m.getText().trim().equals("Banking with Citi")) {
						Thread.sleep(2000);
//				act.moveToElement(m).perform();

						System.out.println("after perform");
						m.click();
						// driver.findElement(By.xpath("/html/body/div[1]/div/div[1]/div[1]/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div[8]/div[2]/div[1]/div")).click();
						System.out.println("after click");
						break;

					}
				}

			//	break;
		//	}
*/
		System.out.println("outoff forloop");

		//// *[@id="popup"]/div/div/div/div/div/div/div/div[8]/div/div
	}

}
