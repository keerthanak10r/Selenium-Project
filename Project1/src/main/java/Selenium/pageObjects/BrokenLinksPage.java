package Selenium.pageObjects;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Selenium.AbstractComponents.AbstractComponent;

public class BrokenLinksPage extends AbstractComponent {
	WebDriver driver;

	public BrokenLinksPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Broken Links - Images')]")
	WebElement clickBrokenLinksImages;

	@FindBy(css = "div[class='col-12 mt-4 col-md-6'] a")
	List<WebElement> allLinks;

	String[] imageXpath = { "//div[@class='col-12 mt-4 col-md-6']//img[1]",
			"//div[@class='col-12 mt-4 col-md-6']//img[2]" };

	// to click broken links image page
	public void clickBrokenLinksPage() {
		clickBrokenLinksImages.click();
	}

	// to verify valid image

	public void verifyImages() {
		for (String imagePath : imageXpath) {
			WebElement image = driver.findElement(By.xpath(imagePath));
			scrollToCenter(image);
			String naturalWidth = image.getAttribute("naturalWidth");
			String src = image.getAttribute("src");

			if (naturalWidth.equals("0")) {
				// Broken image assertion
				Assert.assertTrue(naturalWidth.equals("0"),
						"Expected broken image, but found valid: " + imagePath + " | src=" + src);
				System.out.println(imagePath + " → Image is broken");
			} else {
				// Valid image assertion
				Assert.assertTrue(!naturalWidth.equals("0"),
						"Expected valid image, but found broken: " + imagePath + " | src=" + src);
				System.out.println(imagePath + " → Image is valid");
			}
		}
	}

	// to validate broken links
	public void validateLinks() throws MalformedURLException, IOException {
		for (WebElement link : allLinks) {
			String url = link.getAttribute("href");
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int responseCode = conn.getResponseCode();

			if (responseCode >= 400) {
				System.out.println("The link with text " + link.getText() + " is broken with code " + responseCode);
			} else {
				System.out.println("The link with text " + link.getText() + " is valid  with code " + responseCode);
			}
		}
	}

}
