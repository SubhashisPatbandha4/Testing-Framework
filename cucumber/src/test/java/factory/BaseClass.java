package factory;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.*;

public class BaseClass {
	public static WebDriver driver;
	public static Properties p;
	public static Logger logger;

	public static WebDriver initiallizeBrowser() throws IOException {

		Properties p = getProperties();
		driver=new ChromeDriver();
	
	/*	String browser = p.getProperty("browser");

		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("No Browser Configured");
			return null;
		}

		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));

	 */
		return driver;
	}
	public static WebDriver getWebDriver() {
		return driver;
	}

	public static Properties getProperties() throws IOException {
		FileReader file = new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		p = new Properties();
		p.load(file);
		return p;

	}

	public static Logger getLogger() throws IOException {
		logger = LogManager.getLogger();// Log4J
		return logger;

	}
}
