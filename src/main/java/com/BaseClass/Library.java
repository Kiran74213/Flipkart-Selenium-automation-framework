package com.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Library {

	public static WebDriver driver;
	//Properties is a Java class (from java.util.Properties) used to store key-value pairs.
	//Properties is a helper class specifically for .properties files (key-value pairs).
	public static Properties prop;
	
	public void launchApplication() throws IOException {
		
		FileInputStream input = new FileInputStream("src/test/resources/Properties/Config.Property");
		
		prop = new Properties();
		prop.load(input);
		
		try{
			if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			else if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(prop.getProperty("url")); //launch the browser
		}
		catch(Exception e) {
			System.out.println("Browser didnot launch");
		}
		
	}
	
	public void teardown() {
		driver.close();
	}
}
