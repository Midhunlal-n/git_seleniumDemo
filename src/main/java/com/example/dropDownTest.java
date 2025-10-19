package com.example;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropDownTest {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		driver.get("https://ultimateqa.com/simple-html-elements-for-automation/");

		WebElement dropDown = driver.findElement(By.xpath(
				"//div[@class ='et_pb_blurb_description' and contains(text(),'Select an option and validate that it is selected')]/select"));
		Select dropdownSelect = new Select(dropDown);
		List<WebElement> options = dropdownSelect.getOptions();
		System.out.println("Total options: " + options.size());
		for (WebElement option : options) {
			System.out.println(option.getText());
		}
		
		dropdownSelect.selectByValue("audi");
		driver.quit();
	}

}
