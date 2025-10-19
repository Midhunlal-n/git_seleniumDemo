package com.example;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class radiobuttons {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");

		List<WebElement> radioButtons = driver.findElements(By.xpath("*//input[@type = 'radio' and @name = 'gender']"));
		System.out.println("Total radio buttons: " + radioButtons.size());

		System.out.println("------Before selection------");
		for (WebElement radio : radioButtons) {
			System.out.println(radio.getAttribute("value"));
			System.out.println(radio.isSelected());
			if (radio.getAttribute("value").equals("male")) {
				radio.click();
			}
		}
		Thread.sleep(2000);
		System.out.println("------After selection------");
		for (WebElement radio : radioButtons) {
			System.out.println(radio.getAttribute("value"));
			System.out.println(radio.isSelected());

		}
		driver.quit();
	}
}