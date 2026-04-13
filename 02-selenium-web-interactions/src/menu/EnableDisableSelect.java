package menu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnableDisableSelect {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		
		driver.findElement(By.linkText("Create Account")).click();
		
//		driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		
		boolean abc = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input")).isDisplayed();
		
		if(abc) {
			System.out.println("Full name text box is displayed");
			
		}
		boolean xyz = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input")).isDisplayed();
		
		if(xyz) {
			System.out.println("email box is displayed");
		}else {
			System.out.println("email box is enabled");
		}
		boolean mnc = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input")).isSelected();
		
		if(mnc) {
			System.out.println("radio btn is selected");
		}else {
			System.out.println("radio btn is not selected");
		}
	}
}
