package Dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handlingmenutest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		
		driver.get("https://www.americangolf.co.uk/");
		Actions act = new Actions(driver);
		
		driver.findElement(By.className("termly-styles-module-root-be4014 termly-styles-module-primary-e4f86b termly-styles-module-solid-b0776a termly-styles-button-a4543c termly-styles-modal-f41b40 t-acceptAllButton")).click();
		
		List<WebElement> menus = driver.findElements(By.xpath("//*[@id=\"header-container\"]/div[2]/header/div[1]/div[1]/div[2]/div/div[2]"));
		
		
		
		for(WebElement m : menus) {
			if(m.getText().trim().equalsIgnoreCase("Golf Clubs"))
			{
				System.out.println(m.getText());
				act.moveToElement(m).perform();
				break;
			}
		}
		
	}

}
