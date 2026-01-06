package Selenium.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Selenium.AbstractComponents.AbstractComponent;

public class DynamicPropertiesPage extends AbstractComponent {
	WebDriver driver;
	WebDriverWait wait;

	public DynamicPropertiesPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Dynamic Properties')]")
	WebElement clickDynamicHome;

	@FindBy(id = "enableAfter")
	WebElement enableAfterButton; // initially disabled, becomes enabled after 5s

	@FindBy(id = "colorChange")
	WebElement colorChangeButton; // changes color dynamically

	@FindBy(id = "visibleAfter")
	WebElement visibleAfterButton; // appears after delay

	By enableAfterButtonBy = By.id("enableAfter");

	By visibleAfterButtonBy = By.id("visibleAfter");

	By colorChangeButtonBy = By.id("colorChange");

	// to click Dynamic page
	public void clickDynamicPage() {
		scrollToCenter(clickDynamicHome);
		clickJS(clickDynamicHome);
	}

	public void waitForAllChanges() {
		// Wait for button enabled
		wait.until(d -> d.findElement(enableAfterButtonBy).isEnabled());
		// Wait for element visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(visibleAfterButtonBy));
		scrollToCenter(visibleAfterButton);
		// Wait for color change
		wait.until(d -> d.findElement(colorChangeButtonBy).getCssValue("color").equals("rgba(220, 53, 69, 1)"));
	}

	public boolean isButtonEnabled() {
		return enableAfterButton.isEnabled();
	}

	public boolean isVisibleAfterDisplayed() {
		return visibleAfterButton.isDisplayed();
	}

	public String getFinalColor() {
		return colorChangeButton.getCssValue("color");
	}

}
