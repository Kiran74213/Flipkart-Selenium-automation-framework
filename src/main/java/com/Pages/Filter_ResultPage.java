package com.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.ReuseableFunctions.SeleniumReuseableFun;

public class Filter_ResultPage {

	WebDriver driver;
	SeleniumReuseableFun ru;
	
	public Filter_ResultPage(WebDriver driver) {
		
		this.driver=driver;
		this.ru = new SeleniumReuseableFun(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[text()='vivo']/preceding-sibling::div[1]")
	WebElement brandEle;
	
//	@FindBy(xpath="//div[text()='4 GB']/preceding-sibling::div[1]")
	@FindBy(xpath="//div[contains(text(),'4 GB')]//ancestor::label") //move upward its parent label in DOM to find clickable container
	WebElement ramEle;
	
//	@FindBy(xpath="//div[text()='4000 - 4999 mAh']/preceding-sibling::div[1]")
	@FindBy(xpath="//div[text()='Battery Capacity']")
	WebElement battCapacity;
	@FindBy(xpath="//div[contains(text(),'4000')]//ancestor::label")
	WebElement batEle;
	
	@FindBy(xpath="//div[@class='FrhiFV']//select")
	WebElement minEle;
	
	@FindBy(xpath="//div[@class='WoGl7t']//select")
	WebElement maxEle;
	
	public void brand() {
		ru.click(brandEle);
	}
	public void ram() throws InterruptedException {
		ru.waits();
		ru.click(ramEle);
	}
	public void priceRange() throws InterruptedException {
		ru.waits();
		ru.dropdown(minEle, "10000");
		ru.waits();
		ru.dropdown(maxEle, "20000");
	}
	public void batery() throws InterruptedException {
		
		ru.scrollAndClick(battCapacity); // expand section

		   //Explicit Wait = wait for a specific condition before doing action
//		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		   WebElement batteryOption = wait.until(
//		       ExpectedConditions.visibilityOfElementLocated(
//		           By.xpath("//div[contains(text(),'4000')]//ancestor::label")
//		       )
//		   );
//
//		   JavascriptExecutor js = (JavascriptExecutor) driver;
//		   js.executeScript("arguments[0].click();", batteryOption);
		ru.explicitWait(batEle);
		
	}
}
