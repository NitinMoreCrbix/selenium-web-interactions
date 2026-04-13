package Dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Userdetails {
	
	public static void main(String[] args) {
	
	String firstName = "nitin";
	int i;
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	
	driver.get("https://demoqa.com/webtables");
	
	driver.findElement(By.id("addNewRecordButton")).click();
	driver.findElement(By.id("firstName")).sendKeys(firstName);
	driver.findElement(By.id("lastName")).sendKeys("Vankore");
	driver.findElement(By.id("userEmail")).sendKeys("ankush@gmail.com");
	driver.findElement(By.id("age")).sendKeys("44");
	driver.findElement(By.id("salary")).sendKeys("10000");
	driver.findElement(By.id("department")).sendKeys("Testing");
	
	driver.findElement(By.id("submit")).click();
	
	WebElement tbl =driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]"));
	//reading all rows of table

	
	List<WebElement> rows = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]"));
	
	for(WebElement rr : rows) {
	List<WebElement>userNames = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div[2]/div[2]/div[3]/div[1]/div[2]/div/div/div[1]"));
	
	for(i = 0; i < userNames.size(); i++)
	{
		if(userNames.get(i).getText().contains(firstName))
		{
			System.out.println(firstName);
		System.out.println("firstName and string in web table is got matched!!");
			break;
		}
	}
	
	
	/*WebElement tbl =driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]"));
	//reading all rows of table

	
	List<WebElement> rows = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]"));
	
	for(WebElement rr : rows) {
		
		//reading all columns of single row rr
		
		List<WebElement> col = driver.findElements(By.xpath("//*[@id=\"app\"]/div/div/div/div[2]/div[2]/div[3]/div[1]"));
	//	string s= rr.findElement(null)
		int b=col.size();
		System.out.println(b);
		String str;
		if(b == 1) {
			
				//printing single column of text
				str=col.get(0).getText();
				System.out.println(str);
//				
				/*if(str == firstName) {
					System.out.println(str);
					System.out.println("firstName and string in webtable is got matched!!");
					//str=col.get(0).getText();
				}*/
				/*else
				{
					System..println(str);
					System..println("firstName and string is not matched  in webtable!!");	
				}*/
	
	}
}
}

	
	

