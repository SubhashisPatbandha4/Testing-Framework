package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FBLoginPage extends BasePage {

	public FBLoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='email']")
	WebElement email;

	@FindBy(xpath = "//input[@id='pass']")
	WebElement password;

	@FindBy(xpath = "//button[@name='login']")
	WebElement loginbtn;

	@FindBy(xpath = "//a[text()='Forgotten password?']")
	WebElement forgottenPassword;

	public void navigateToLoginPage() throws Exception {
		driver.get("https://www.facebook.com");
	}

	public void enterUserNameAndPassword(String e, String p) throws Exception {
		email.sendKeys(e);
		password.sendKeys(p);

	}

	public void clickOnSubmit() throws Exception {
		loginbtn.click();
	}

	public String getLandingPageHeading() throws Exception {
		return driver.getTitle();
	}
}
