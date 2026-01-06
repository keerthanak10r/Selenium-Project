package Selenium.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.js = (JavascriptExecutor) driver;
	}

	// wait for the element
	public WebElement waitForElementToBeVisible(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// wait for all elements to appear
	public List<WebElement> waitForElementsToAppear(List<WebElement> element) {
		return wait.until(ExpectedConditions.visibilityOfAllElements(element));
	}

	// scroll to center
	public void scrollToCenter(WebElement ele) {
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
	}

	// from js click
	public void clickJS(WebElement ele) {
		js.executeScript("arguments[0].click();", ele);
	}

	// wait before clicking
	public void waitToClick(WebElement ele) {
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
	}

	// element to clickable
	public WebElement elementToBeClickable(By ele) {
		return wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

	// invisibility of element
	public Boolean invisibilityOfElementLocated(By ele) {
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(ele));
	}

	// presenceOfElementLocated
	public void presenceOfElementLocated(By ele) {
		wait.until(ExpectedConditions.presenceOfElementLocated(ele));
	}

	// element to clickable
	public WebElement elementToBeClickable(WebElement ele) {
		return wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

	public WebElement visibilityOfElementLocated(By ele) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(ele));
	}
}
