package com.Pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ReuseableFunctions.SeleniumReuseableFun;

public class SearchPage {
	
	WebDriver driver;
	SeleniumReuseableFun ru;
	
	public SearchPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@name='q']")
	WebElement scrhTextEle;
	
	@FindBy(xpath="//html[@lang='en-IN']")
	WebElement homePageEle;
	
	@FindBy(xpath="//html[@lang='en']")
	WebElement searchResult;
	
	@FindBy(xpath="//div/div[@class=\"col col-7-12\"]")
	List<WebElement> entireResult;
	
	@FindBy(xpath="//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[4]/div/div/div/a/div[2]/div[1]")
	WebElement thrdEle;
	
	public void enterSearchText(String Text) {
		ru = new SeleniumReuseableFun(driver);
		ru.enterValue(scrhTextEle, Text);
	}
	public void clickSearch() {
		scrhTextEle.sendKeys(Keys.ENTER);
	}
	
	public void homePage() {
		System.out.println(homePageEle.isDisplayed());
	}
	
	public void resultPage() {
		System.out.println(searchResult.isDisplayed());
		System.out.println(driver.getTitle());
	}
	
	
	
	public void printAllResult() {
		ru.extractAllResultElets(entireResult);
	}
	
	public void printThirdResult() {
		ru.printResult(thrdEle);
	}
}
