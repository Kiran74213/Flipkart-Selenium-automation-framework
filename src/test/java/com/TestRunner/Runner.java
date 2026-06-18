
package com.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/Features",
	    glue = {"com.StepDefinitions", "com.Hooks"},
	    monochrome = true,
	    plugin = {"html:target/cucumber.html"}
	)
public class Runner extends AbstractTestNGCucumberTests{

}

// When you click Run, TestNG starts execution.-> TestNG tells Cucumber:“Run all scenarios from the feature files” ->

// Now Cucumber:
// 				Goes to Features folder
// 				Finds .feature files
// 				Loads step definition classes from glue
