package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "FeaturesFiles",
		glue ="com.StepDefination",
		dryRun=false,
		plugin = "html:./CucumberReport/Report.html",
		tags = "@multi"
		)

public class run  extends AbstractTestNGCucumberTests{

}
