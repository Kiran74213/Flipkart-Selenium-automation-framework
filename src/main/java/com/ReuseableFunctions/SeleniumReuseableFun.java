package com.ReuseableFunctions;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;

public class SeleniumReuseableFun extends Library {
	
	WebDriver driver;
	public SeleniumReuseableFun(WebDriver driver) {
		
		this.driver=driver;
	}
	
	//Enter the text of the element
	public void enterValue(WebElement element, String Text) {
		try {
			element.sendKeys(Text);
		}
		catch(Exception e) {
			System.out.println("No such element exception");
		}
	}
	
	//Click the element
	public void click(WebElement element) {
		try {
			element.click();
		}
		catch(Exception e) {
			System.out.println("No such Elelement Exception");
		}
	}
	
	//Get the title of the page
	public void getTitle() {
		try {
			System.out.println(driver.getTitle());
		}
		catch(Exception e) {
			System.out.println("Could not get the Title");
		}
	}
	
	
	//Take the screenshot of the test case
	public void getScreenshot(String path) {
		TakesScreenshot TS = (TakesScreenshot)driver;
		File source = TS.getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(source, new File(path));
		}
		catch(Exception e) {
			System.out.println("Screenshot not found");
		}
	}
	
	
	// Method to extract and print text from a list of WebElements
	public void extractAllResultElets(List<WebElement> elements) {
		// Create a reference to the list of elements
		List<WebElement> extractEle = elements;
		System.out.println(extractEle.size());
		
		// Loop through each WebElement in the list
		for(WebElement ele:extractEle) {
			String restEle = ele.getText();
			System.out.println("***************************************************************");
			System.out.println(restEle);
		}
	}

	public void printResult(WebElement ele) {
		System.out.println(ele.getText());
	}
	
	
	// Select value from Dropdown
	public void dropdown(WebElement dropEle, String dropValue) {
		
		Select drop = new Select(dropEle);
		drop.selectByValue(dropValue);
	}
	
	public void scrollAndClick(WebElement element) {
	    JavascriptExecutor je = (JavascriptExecutor) driver;
	    je.executeScript("arguments[0].scrollIntoView(true);", element);
	    je.executeScript("arguments[0].click();", element);
	}
	
	public void waits() throws InterruptedException {
		Thread.sleep(2000);
	}
	
	public void explicitWait(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement batteryOption = wait.until(
		    ExpectedConditions.visibilityOf(element)
		);

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", batteryOption);
	}
}
