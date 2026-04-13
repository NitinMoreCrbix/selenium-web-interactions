package Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rediff.com");
		driver.findElement(By.partialLinkText("Create")).click();
		
		WebElement chkbox = driver.findElement(By.cssSelector("input[name^='chk_alt']"));
		System.out.println("Before....");
		System.out.println("Visible="+chkbox.isDisplayed());
		System.out.println("Enable="+chkbox.isEnabled());
		System.out.println("selected="+chkbox.isSelected());
		
		if(chkbox.isSelected()==false) {
			chkbox.click();
		}
		System.out.println("After....");
		System.out.println("visible="+chkbox.isDisplayed());
		System.out.println("Enable="+chkbox.isEnabled());
		System.out.println("selected="+chkbox.isSelected());

		
	}

}
