package Selenium.pageObjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class TextBoxPage extends AbstractComponent {
	WebDriver driver;

	// List<String> userdetails = new ArrayList<>(List.of("Keerthana",
	// "keerthana@gmail.com",
	// "No 10, 3rd main road , Krishnanagar , bangalore-560080", "No 10, 3rd main
	// road Chennai-569833"));

	public TextBoxPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//ul[@class='menu-list']/li[contains(.,'Text Box')]")
	WebElement textBoxButton;

	@FindBy(id = "userName")
	WebElement userName;

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(css = "#currentAddress")
	WebElement currentAddress;

	@FindBy(css = "textarea[id='permanentAddress']")
	WebElement permanentAddress;

	@FindBy(id = "submit")
	WebElement submitButton;

	@FindBy(xpath = "//div[@class='border col-md-12 col-sm-12'] /p")
	List<WebElement> allUserDetails;

	// click text box page
	public void clickTextBoxPage() {
		textBoxButton.click();
	}

	// to fill details in textbox page
	/*
	 * public void fillTextBoxPage() { userName.sendKeys(userdetails.get(0));
	 * userEmail.sendKeys(userdetails.get(1));
	 * currentAddress.sendKeys(userdetails.get(2));
	 * permanentAddress.sendKeys(userdetails.get(3)); }
	 */

	public void fillTextBoxPage(String fullName, String email, String currentAddresss, String permanentAddresss) {
		userName.clear();
		userName.sendKeys(fullName);
		userEmail.clear();
		userEmail.sendKeys(email);
		currentAddress.clear();
		currentAddress.sendKeys(currentAddresss);
		permanentAddress.clear();
		permanentAddress.sendKeys(permanentAddresss);
	}

	// to click submit button
	public void clickSubmitButton() {
		waitForElementToBeVisible(submitButton);
		scrollToCenter(submitButton);
		clickJS(submitButton);
	}

	// to get all user details
	public List<String> getUserDetails() {
		return allUserDetails.stream().map(ele -> ele.getText().split(":")[1].trim()).collect(Collectors.toList());
	}

}
