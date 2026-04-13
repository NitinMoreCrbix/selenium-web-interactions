package Dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {
	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver();
	driver.get("https://Money.rediff.com/sectors/bse/bankex");
	driver.manage().window().maximize();
	
	WebElement tbl = driver.findElement(By.tagName("table"));
	
	//reading all rows of table
	List<WebElement> rows = tbl.findElements(By.tagName("tr"));
	
	for(WebElement rr : rows) {
		//reading all columns of single row rr..
		List<WebElement> col = rr.findElements(By.tagName("td"));
		for(WebElement c:col) {
			//printing single column of text 
			System.out.println(c.getText());
		}
	}
	}
	
}
