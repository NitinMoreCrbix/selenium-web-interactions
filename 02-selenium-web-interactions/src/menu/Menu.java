package menu;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Menu{
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://demoqa.com/menu");
		Actions act = new Actions(driver);
		
//		List <WebElement> menus = driver.findElements(By.xpath("/html/body/div[3]/div[2]/div[2]/div/ul"));
		WebElement menu = driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[2]/div/ul"));
		
		Actions builder = new Actions(driver);
		
		builder.moveToElement(menu).click();
		
		System.out.println(menu.getText());
		
		//for(WebElement m : menus)
		//{
			/*if(m.getText().trim().equalsIgnoreCase("About Us"));
			{*/
			//	System.out.println(m.getText());
//				act.moveToElement(m).perform();
				//break;
		//	}
		//}
		
		List<WebElement> submenus = driver.findElements(By.xpath("/html/body/div[3]/div[2]/div[2]/div/ul/li[2]/a"));
		for(WebElement m1 : submenus)
		{
			System.out.println(m1.getText());
			builder.moveToElement(m1).perform();
//			m1.click();
//			break;
		}
	}

}
