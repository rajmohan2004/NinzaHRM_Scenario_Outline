package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/featureFiles/PostFeat.feature",
	    glue = "stepDefinitions",
	    plugin = {"pretty", "html:target/cucumber-report.html"},
	    monochrome = true
	)

public class PostTest extends AbstractTestNGCucumberTests{

}
