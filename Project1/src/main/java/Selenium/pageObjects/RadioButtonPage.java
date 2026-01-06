package Selenium.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Selenium.AbstractComponents.AbstractComponent;

public class RadioButtonPage extends AbstractComponent {
	WebDriver driver;

	public RadioButtonPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Radio Button')]")
	WebElement RadioButton;

	@FindBy(id = "impressiveRadio")
	WebElement clickImpressive;

	@FindBy(css = ".mt-3")
	WebElement successMsg;

	// click radio button page
	public void clickRadioPage() {
		RadioButton.click();
	}

	// to click impressive button
	public void clickRadioImp() {
		scrollToCenter(clickImpressive);
		clickJS(clickImpressive);

	}

	// to verify if its selected

	public void verifyImpressiveIsSelected(String expectedImp) {

		// String expectedImp="Impressive";
		String successmsg = successMsg.getText();
		String[] successMsgg = successmsg.split(" ");
		if (clickImpressive.isSelected()) {
			System.out.println("Radio button " + expectedImp + " was successfully selected.");
			Assert.assertEquals(successMsgg[3], expectedImp);

		} else {
			System.out.println("Radio button " + expectedImp + " was not selected.");
		}
	}

}
