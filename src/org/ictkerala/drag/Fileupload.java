package org.ictkerala.drag;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Fileupload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        ChromeOptions options=new ChromeOptions();
        
        driver.get("https://demoqa.com/upload-download");
        String filepath="D:\\SDET\\javaexp.txt";
        WebElement upload=driver.findElement(By.id("uploadFile"));
        upload.click();
        upload.sendKeys("filepath");
        

	}

}
