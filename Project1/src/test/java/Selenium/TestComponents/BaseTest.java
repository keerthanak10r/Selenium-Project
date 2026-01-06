package Selenium.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Selenium.pageObjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public Properties properties;

	@BeforeClass(alwaysRun = true)
	public void setUpDriver() throws IOException {

		Properties pro = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\resources\\GlobalData.properties");
		pro.load(fis);

		String browserName = pro.getProperty("browser");

		// Configure Chrome to download into project folder (used in Upload/Download)
		HashMap<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("profile.default_content_settings.popups", 0);
		chromePrefs.put("download.default_directory", System.getProperty("user.dir"));

		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", chromePrefs);

		if (browserName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver(options);

		}
		driver.manage().window().maximize();
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	public LandingPage launchApplication() throws IOException {
		// Navigate to the site and open "Elements"
		LandingPage landing = new LandingPage(driver);
		landing.goTo();
		landing.clickElements();
		return landing;
	}
}
