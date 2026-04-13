package Dropdown;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.google.common.io.Files;

public class GoogleScreenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		File folder = new File("D:\\Screenshots");
		if (!folder.exists()) {
			folder.mkdirs();
		}
		
		//typeCasting
		TakesScreenshot ts = (TakesScreenshot) driver;
		//take screenshot and store in heap area
		File src = ts.getScreenshotAs(OutputType.FILE);
		//but we want in our location
		//path+fileName+extension
		File destFile = new File("D:\\Screenshots\\GoogleImage.jpg");
		//copy from source and paste it in destination
		FileUtils.copyFile(src, destFile);
		
		//through downcasting
//		RemoteWebDriver rwd = (RemoteWebDriver) driver;
//		File src1 = rwd.getScreenshotAs(OutputType.FILE);
//		File dest1 = new File("D:\\Screenshots\\GoogleImage.jpg\\second.jpg");
//		Files.copy(src1, dest1);
		
	}
}
