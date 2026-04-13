package Dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rediff.com");
		driver.findElement(By.partialLinkText("Create")).click();
		
		WebElement DropList =driver.findElement(By.id("Country"));
		 
		Select contries = new Select(DropList);
		
		System.out.println("selected countries "+contries.getFirstSelectedOption().getText());
		
		List<WebElement> countryList = contries.getOptions();
		
		System.out.println("Total contries: "+countryList.size());
		
		contries.selectByIndex(1);
		
		System.out.println("Selected country"+contries.getFirstSelectedOption().getText());
		
	}

}
