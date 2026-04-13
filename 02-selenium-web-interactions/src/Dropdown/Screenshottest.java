package Dropdown;

import java.io.File;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshottest {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://istqb.in");

        // Take screenshot
        File f1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Save to existing D:\Screenshots folder
        File destFile = new File("D:\\Screenshots\\istqb_screenshot.jpg");

        // Save file
        FileUtils.copyFile(f1, destFile);

        System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());

        driver.quit();
    }
}
