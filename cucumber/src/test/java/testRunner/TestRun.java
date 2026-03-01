package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = { "features" },
		glue = {"stepDefinations"},
		monochrome=true,
		dryRun = false,
		plugin= {
			"pretty",
			"html:target/html-report.html",
			"junit:target/junit-report.junit",
			"json:target/json-report.json"
			
		})     // Set to true to check mapping between steps and step definitions without executing tests
	
public class TestRun {

}
