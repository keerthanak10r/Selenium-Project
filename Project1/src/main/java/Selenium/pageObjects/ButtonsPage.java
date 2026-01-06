package Selenium.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class ButtonsPage extends AbstractComponent {
	WebDriver driver;
	Actions actions;

	public ButtonsPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.actions = new Actions(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Buttons')]")
	WebElement clickButtonHome;

	@FindBy(id = "doubleClickBtn")
	WebElement doubleClickButton;

	@FindBy(id = "doubleClickMessage")
	WebElement messageDoubleClick;

	@FindBy(id = "rightClickBtn")
	WebElement rightClickButton;

	@FindBy(id = "rightClickMessage")
	WebElement messageRightClick;

	@FindBy(xpath = "//button[text()='Click Me']")
	WebElement clickMeButton;

	@FindBy(id = "dynamicClickMessage")
	WebElement messageClickMe;

	By doubleClickButtonBy = By.id("doubleClickBtn");

	By rightClickButtonBy = By.id("rightClickBtn");

	By clickMeButtonBy = By.xpath("//button[text()='Click Me']");

	// to click buttons page
	public void clickButtonPage() {
		clickButtonHome.click();
	}

	// to click double click button
	public void clickDoubleClickButton() {
		elementToBeClickable(doubleClickButtonBy);
		scrollToCenter(doubleClickButton);
		actions.moveToElement(doubleClickButton).pause(Duration.ofMillis(100)).doubleClick().perform();
		waitForElementToBeVisible(messageDoubleClick);
	}

	// to verify if its double clicked
	public String verifyDoubleClicked() {
		String message = messageDoubleClick.getText();
		System.out.println("Message after double click: " + message);
		return message;
	}

	// to click right click button
	public void clickRightClickButton() {
		elementToBeClickable(rightClickButtonBy);
		scrollToCenter(rightClickButton);
		actions.moveToElement(rightClickButton).pause(Duration.ofMillis(100)).contextClick().perform();
		waitForElementToBeVisible(messageRightClick);
	}

	// to verify if its right clicked
	public String verifyRightClicked() {
		String message = messageRightClick.getText();
		System.out.println("Message after right click: " + message);
		return message;
	}

	// to click click me button
	public void clickButton() {
		elementToBeClickable(clickMeButtonBy);
		scrollToCenter(clickMeButton);
		actions.moveToElement(clickMeButton).pause(Duration.ofMillis(100)).click().perform();
		waitForElementToBeVisible(messageClickMe);
	}

	// to verify if its clicked me
	public String verifyClickedButton() {
		String message = messageClickMe.getText();
		System.out.println("Message after click me: " + message);
		return message;
	}
}
