package stepDefinations;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	@Before
	public void setup() throws IOException {
		BaseClass.driver = BaseClass.initiallizeBrowser();
		BaseClass.p = BaseClass.getProperties();
	}

	@After
	public void tearDown() {
		BaseClass.driver.quit();

	}

	@AfterStep
	public void addScreenShot(Scenario scenario) {
		TakesScreenshot ts = ((TakesScreenshot) BaseClass.driver);
		byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png", scenario.getName());
	}
}
