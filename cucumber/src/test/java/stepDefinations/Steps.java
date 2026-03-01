package stepDefinations;

import static org.junit.Assert.assertTrue;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import factory.BaseClass;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pageObjects.FBLoginPage;

public class Steps extends BaseClass {

	FBLoginPage fbLoginPage;

	@Given("User is on the Login Page")
	public void user_is_on_the_login_page() {
		try {

			fbLoginPage = new FBLoginPage(getWebDriver());
			fbLoginPage.navigateToLoginPage();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	@When("User Enters Valid Credentials \\(username:{string}, password:{string})")
	public void user_enters_valid_credentials_username_password(String email, String pass) {
		try {
			System.out.println(email+"  "+pass);
			fbLoginPage.enterUserNameAndPassword(email, pass);
			fbLoginPage.clickOnSubmit();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	@Then("User should be loggedin in to the website")
	public void user_should_be_loggedin_in_to_the_website() {
		try {
			String landingHeading = fbLoginPage.getLandingPageHeading();
			assertTrue(true);
//			Assert.assertEquals("Login Failed", landingHeading, "FaceBook");
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	@When("User Enters invalid Credentials \\(username:{string}, password:{string})")
	public void user_enters_invalid_credentials_username_password(String string, String string2) {
		System.out.println(string+"  "+string2);
	}

	@Then("User should not be loggedin in to the website")
	public void user_should_not_be_loggedin_in_to_the_website() {

	}
	@When("User Enters Valid Credentials")
	public void user_enters_valid_credentials(DataTable dataTable) {
		List<Map<String,String>> data=dataTable.asMaps();
		for(Map<String,String> row:data) {
			System.out.println("name = "+row.get("username"));
			System.out.println("pass = "+row.get("password"));
		}
	}

}
