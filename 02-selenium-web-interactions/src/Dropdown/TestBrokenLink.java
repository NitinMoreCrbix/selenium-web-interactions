package Dropdown;

import java.net.URL;
import java.util.Iterator;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBrokenLink {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		List<WebElement> link=driver.findElements(By.tagName("a"));
		Iterator<WebElement> it = link.iterator();
		String url;
		while(it.hasNext()) {
			url=it.next().getAttribute("href");
			System.out.println(url);
			if(url == null || url.isEmpty()) {
				System.out.println("url is either not configured for anchor tag or it is empty");
				continue;
			}
			String homePage="https://www.google.com/";
			if(!url.startsWith(homePage)) {
				System.out.println("url belongs to another domain,skipping it.");
				
				continue;
			}
			try {
				HttpsURLConnection huc;
				huc = (HttpsURLConnection)(new URL(url).openConnection());
				 huc.setRequestMethod("HEAD");
				huc.connect();
				
				int respCode = huc.getResponseCode();
				if(respCode>=400) {
					System.out.println(url+"is a broken link");
				}
				else {
					System.out.println(url+"is a valid link");
				
				}
			}
			catch(Exception ex) {
			}
			}
		}
	
}
