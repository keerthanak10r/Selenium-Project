package Selenium.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='category-cards']/div[1]")
	WebElement elementsButton;

	// wait for elements and click on elements
	public void clickElements() {
		waitForElementToBeVisible(elementsButton);
		scrollToCenter(elementsButton);
		waitToClick(elementsButton);
	}

	// to get link
	public void goTo() {
		driver.get("https://demoqa.com/");
	}
}
