package Selenium.tests;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Links {

	public static void main(String[] args) {

		// to initialize driver and launch browser with url
		WebDriver driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/");

		// wait for elements and click on elements
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='category-cards']/div[1]")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();

		// to click inks page
		WebElement linksButton = driver.findElement(By.xpath("(//li[@id='item-5'])[1]"));
		wait.until(ExpectedConditions.elementToBeClickable(linksButton));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", linksButton);
		linksButton.click();

		// Find and click home link
		WebElement homeLink = driver.findElement(By.id("simpleLink"));
		wait.until(ExpectedConditions.elementToBeClickable(homeLink));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", homeLink);
		Actions actions = new Actions(driver);
		actions.click(homeLink).perform();

		// to get all windows ids
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> it = allWindows.iterator();

		String parentTab = it.next();
		String homeTab = it.next();

		driver.switchTo().window(homeTab);

		// Validate URL and title
		String url = driver.getCurrentUrl();
		if (!url.startsWith("https://demoqa.com")) {
			throw new AssertionError("Home link did not navigate to DemoQA. URL: " + url);
		}
		System.out.println("Home link opened: " + url);

		// Close new tab and return to original
		driver.close();
		driver.switchTo().window(parentTab);

		// Find and click home1M link
		WebElement home1MLink = driver.findElement(By.id("dynamicLink"));
		wait.until(ExpectedConditions.elementToBeClickable(home1MLink));
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", home1MLink);
		// Actions actions=new Actions(driver);
		actions.click(home1MLink).perform();

		// to get all windows ids
		Set<String> allWindows1 = driver.getWindowHandles();
		Iterator<String> itt = allWindows1.iterator();
		String parentTab1 = itt.next();
		String homeTab1 = itt.next();
		driver.switchTo().window(homeTab1);

		// Validate URL and title
		String url1 = driver.getCurrentUrl();
		if (!url1.startsWith("https://demoqa.com")) {
			throw new AssertionError("Home1M link did not navigate to DemoQA. URL: " + url);
		}
		System.out.println("Home1M link opened: " + url1);

		// Close new tab and return to original
		driver.close();
		driver.switchTo().window(parentTab1);

		/*
		 * //to click created WebElement
		 * createdButton=driver.findElement(By.id("created"));
		 * wait.until(ExpectedConditions.elementToBeClickable(createdButton));
		 * //((JavascriptExecutor)
		 * driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
		 * createdButton); actions.moveToElement(createdButton).click().perform();
		 */

		// 3) Click an API link Created
		By createdLink = By.id("created");
		WebElement created = wait.until(ExpectedConditions.elementToBeClickable(createdLink));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", created);

		// Use Actions for reliable click
		new Actions(driver).moveToElement(created).pause(Duration.ofMillis(50)).click().perform();

		// get response id linkResponse
		// WebElement responseMsg=driver.findElement(By.cssSelector("#linkResponse"));
		By responseBox = By.id("linkResponse");
		wait.until(ExpectedConditions.presenceOfElementLocated(responseBox));
		// Then for it to be visible
		WebElement response = wait.until(ExpectedConditions.visibilityOfElementLocated(responseBox));

		// Non-empty text
		wait.until(d -> !response.getText().trim().isEmpty());

		// validate response
		String text = response.getText();
		// System.out.println("Response after clicking : " + text);
		String expectedStatus = "201";
		String expectedText = "Created";

		if (text.contains(expectedStatus) && text.toLowerCase().contains(expectedText.toLowerCase())) {
			System.out.println("Validation passed: " + text);
		} else {
			throw new AssertionError(
					"Expected status " + expectedStatus + " and text '" + expectedText + "', but got: " + text);
		}
		// 3) Click on No content api link
		By noContentLink = By.id("no-content");
		WebElement noContent = wait.until(ExpectedConditions.elementToBeClickable(noContentLink));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", noContent);

		// Use Actions for reliable click
		new Actions(driver).moveToElement(noContent).pause(Duration.ofMillis(50)).click().perform();

	}

}
