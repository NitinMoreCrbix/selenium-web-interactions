package Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlldropOperation {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rediff.com");
		driver.findElement(By.partialLinkText("Create")).click();
		//all DropDown operations...
		
		WebElement dropList = driver.findElement(By.id("country"));
		Select contries = new Select(dropList);
		
		System.out.println("selected contries: "+contries.getFirstSelectedOption().getText());
		
		contries.selectByIndex(3);
		
		System.out.println("selected contries after indexing: "+contries.getFirstSelectedOption().getText());
		
		//select by visible text
		
		contries.selectByVisibleText("Belize");
		
		System.out.println("select by visible text: "+contries.getFirstSelectedOption().getText());
		
		//select by value
		
		contries.selectByValue("15");
		
		System.out.println("select by value: "+contries.getFirstSelectedOption().getText());
		
		
		
	}

}
