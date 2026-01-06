package Selenium.pageObjects;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Selenium.AbstractComponents.AbstractComponent;

public class LinksPage extends AbstractComponent {
	WebDriver driver;
	Actions actions;
	WebDriverWait wait;

	public LinksPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.actions = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//li[@id='item-5'])[1]")
	WebElement clickLinkButton;

	@FindBy(id = "simpleLink")
	WebElement clickHomeLinkButton;

	@FindBy(id = "dynamicLink")
	WebElement clickHome1LinkButton;

	@FindBy(id = "created")
	WebElement createdLink;

	@FindBy(id = "linkResponse")
	WebElement responseBox;

	@FindBy(id = "no-content")
	WebElement noContentLink;

	@FindBy(id = "moved")
	WebElement movedLink;

	@FindBy(id = "bad-request")
	WebElement badRequest;

	@FindBy(id = "unauthorized")
	WebElement unauthorized;

	@FindBy(id = "forbidden")
	WebElement forbidden;

	@FindBy(id = "invalid-url")
	WebElement notFound;

	By responseBoxBy = By.id("linkResponse");

	By createdLinkBy = By.id("created");

	// to click links page
	public void clickLinksPage() {
		clickLinkButton.click();
	}

	// Find and click home link
	public void openHomeLinkAndValidate(String expectedBaseUrl) {

		elementToBeClickable(clickHomeLinkButton);
		scrollToCenter(clickHomeLinkButton);
		actions.click(clickHomeLinkButton).perform();

		// to get all windows ids
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> it = allWindows.iterator();

		String parentTab = it.next();
		String homeTab = it.next();

		driver.switchTo().window(homeTab);

		// Validate URL and title
		String url = driver.getCurrentUrl();
		if (!url.startsWith(expectedBaseUrl)) {
			throw new AssertionError("Home link did not navigate to DemoQA. URL: " + url);
		}
		System.out.println("Home link opened successfully: " + url);

		// Close new tab and return to original
		driver.close();
		driver.switchTo().window(parentTab);
	}

	// Find and click home1M link
	public void openHome1LinkAndValidate(String expectedBaseUrl) {

		elementToBeClickable(clickHome1LinkButton);
		scrollToCenter(clickHome1LinkButton);
		actions.click(clickHome1LinkButton).perform();

		// to get all windows ids
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> it = allWindows.iterator();

		String parentTab = it.next();
		String homeTab = it.next();

		driver.switchTo().window(homeTab);

		// Validate URL and title
		String url = driver.getCurrentUrl();
		if (!url.startsWith(expectedBaseUrl)) {
			throw new AssertionError("Home1 link did not navigate to DemoQA. URL: " + url);
		}
		System.out.println("Home1 link opened successfully: " + url);

		// Close new tab and return to original
		driver.close();
		driver.switchTo().window(parentTab);
	}

	// Click an API link Created
	public void clickCreatedLink() {
		elementToBeClickable(createdLink);
		scrollToCenter(createdLink);
		new Actions(driver).moveToElement(createdLink).pause(Duration.ofMillis(50)).click().perform();
		// Thread.sleep(3000);
	}

	// validate response
	public void validateResponseMsg(String expectedStatus, String expectedText) {

		presenceOfElementLocated(responseBoxBy);

		// Wait until it contains the expected status code
		wait.until(ExpectedConditions.textToBePresentInElementLocated(responseBoxBy, expectedStatus));
		// And also contains expected text (case-insensitive)
		wait.until(d -> {
			String t = driver.findElement(responseBoxBy).getText().trim().toLowerCase();
			return t.contains(expectedText.toLowerCase());
		});
		// re-fetch to void cache text
		String text = driver.findElement(responseBoxBy).getText().trim();
		if (text.contains(expectedStatus) && text.toLowerCase().contains(expectedText.toLowerCase())) {
			System.out.println("Validation passed: " + text);
		} else {
			throw new AssertionError(
					"Expected status " + expectedStatus + " and text '" + expectedText + "', but got: " + text);
		}

	}

	// Click an API link No Content
	public void clickNoContentLink() {
		elementToBeClickable(noContentLink);
		scrollToCenter(noContentLink);
		new Actions(driver).moveToElement(noContentLink).pause(Duration.ofMillis(50)).click().perform();
	}

	// Click an API link No Content
	public void clickMovedLink() {
		elementToBeClickable(movedLink);
		scrollToCenter(movedLink);
		new Actions(driver).moveToElement(movedLink).pause(Duration.ofMillis(50)).click().perform();
	}

	// Click an API link Bad Request
	public void clickBadRequestLink() {
		elementToBeClickable(badRequest);
		scrollToCenter(badRequest);
		new Actions(driver).moveToElement(badRequest).pause(Duration.ofMillis(50)).click().perform();
	}

	// Click an API link Unauthorized
	public void clickUnauthorizedLink() {
		elementToBeClickable(unauthorized);
		scrollToCenter(unauthorized);
		new Actions(driver).moveToElement(unauthorized).pause(Duration.ofMillis(50)).click().perform();
	}

	// Click an API link forbidden
	public void clickForbiddenLink() {
		elementToBeClickable(forbidden);
		scrollToCenter(forbidden);
		new Actions(driver).moveToElement(forbidden).pause(Duration.ofMillis(50)).click().perform();
	}

	// Click an API link Not Found
	public void clickNotFoundLink() {
		elementToBeClickable(notFound);
		scrollToCenter(notFound);
		new Actions(driver).moveToElement(notFound).pause(Duration.ofMillis(50)).click().perform();
	}

}
