package com.StepDefinitions;

import java.io.IOException;

import com.BaseClass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchMobile_TestCase extends Library {

	SearchPage sp;
	
	@Given("Launch the Flipkart Application")
	public void launch_the_flipkart_application() throws IOException {
	    
		launchApplication();
	}

	@When("Close the popup")
	public void close_the_popup() {
	    System.out.println(driver.getTitle());
		
	}

	@Then("It should Navigate to the Home Page")
	public void it_should_navigate_to_the_home_page() {
		sp = new SearchPage(driver);
		sp.homePage();
	}

	@Given("Text enter in the Search Field")
	public void text_enter_in_the_search_field() {
		sp.enterSearchText("mobile");
	}

	@When("Click the Search button")
	public void click_the_search_button() {
		sp.clickSearch();
	}

	@Then("It should navigate the search result page and display the relavent details")
	public void it_should_navigate_the_search_result_page_and_display_the_relavent_details() {
		sp.resultPage();
	}
	
	@Then("Extract the result and print in the console")
	public void extract_the_result_and_print_in_the_console() {
	    sp.printAllResult();
	}

	@Then("Print the third result in the console")
	public void print_the_third_result_in_the_console() {
		System.out.println("This is Third Result @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	    sp.printThirdResult();
	}




}
