package com.StepDefinitions;

import com.BaseClass.Library;
import com.Pages.Filter_ResultPage;
import com.ReuseableFunctions.SeleniumReuseableFun;

import io.cucumber.java.en.Then;

public class Filter_ResultPage_StepDefinitions extends Library {

	Filter_ResultPage fr;
	SeleniumReuseableFun sr;
	
	@Then("Select the Brand")
	public void select_the_brand() throws InterruptedException {
		sr = new SeleniumReuseableFun(driver);
		fr=new Filter_ResultPage(driver);
	    fr.brand();
//	    sr.waits();
	    
	}

	@Then("Select the Ram")
	public void select_the_ram() throws InterruptedException {
//		sr.waits();
	    fr.ram();
	}

	@Then("Select the Price range")
	public void select_the_price_range() throws InterruptedException {
	    fr.priceRange();
	}

	@Then("Select the Batery Capacity")
	public void select_the_batery_capacity() throws InterruptedException {
		
	    fr.batery();
	}

	@Then("It should display the Relevent result")
	public void it_should_display_the_relevent_result() {
	    
	}



}
