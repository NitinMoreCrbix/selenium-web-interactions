package Dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class radiobtntest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rediff.com/");
		driver.findElement(By.partialLinkText("Create")).click();
		
		WebElement radiobtn = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input"));
		System.out.println("Before...");
		System.out.println("visible="+radiobtn.isDisplayed());
		System.out.println("enable="+radiobtn.isEnabled());
		System.out.println("selected="+radiobtn.isSelected());
		
		
		if(radiobtn.isSelected() == false) {
			radiobtn.click();
		}
		System.out.println("After...");
		System.out.println("visible="+radiobtn.isDisplayed());
		System.out.println("enable="+radiobtn.isEnabled());
		System.out.println("selected="+radiobtn.isSelected());
		
		
	}

}
