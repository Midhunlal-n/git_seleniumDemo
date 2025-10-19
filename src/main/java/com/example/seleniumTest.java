
package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class seleniumTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
 
		driver.get("https://www.google.com");
		System.out.println("Title: " + driver.getTitle());
		driver.findElement(By.xpath("//*[@id='APjFqb']")).sendKeys("maven");
		Thread.sleep(5000);
		driver.findElement(By.xpath("*//div[@aria-label='maven repository']")).click();
		System.out.println("Search page Title: " + driver.getTitle());
		driver.quit();
		
	}

}
