package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src\\test\\resources\\features\\placeOrder.feature",
		glue = {"stepDefinition"},	
		dryRun=false,		
		monochrome=true,
		plugin= {"html:test-output/report/HTMLReport.html"}
		)

public class PlaceOrderRunner extends AbstractTestNGCucumberTests
{

}
