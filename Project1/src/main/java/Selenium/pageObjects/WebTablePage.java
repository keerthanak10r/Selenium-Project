package Selenium.pageObjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class WebTablePage extends AbstractComponent {
	WebDriver driver;
	// List<String> details = new ArrayList<>(Arrays.asList("Ram", "Hande",
	// "Ram@gmail.com", "25", "100000", "Finance"));

	public WebTablePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Web Tables')]")
	WebElement webTablePageButton;

	@FindBy(id = "addNewRecordButton")
	WebElement clickAddButton;

	@FindBy(css = "#submit")
	WebElement clickSubmitButton;

	@FindBy(xpath = "//div[@role='gridcell'][1]")
	List<WebElement> firstColList;

	@FindBy(id = "firstName")
	WebElement firstName;

	@FindBy(id = "lastName")
	WebElement lastName;

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "age")
	WebElement age;

	@FindBy(id = "salary")
	WebElement salary;

	@FindBy(id = "department")
	WebElement department;

	@FindBy(xpath = "//div[@role='gridcell'][1]")
	List<WebElement> firstColListRefresh;

	By updatedRow = By.cssSelector("div.modal-content");

	By refreshedTable = By.xpath("//div[@role='gridcell']");

	// click web tables page
	public void clickSubmitPage() {
		webTablePageButton.click();
	}

	// click on add button
	public void clickAddButton() {
		clickAddButton.click();
	}

	// fill details to add page
	/*
	 * public void fillDetails() { firstName.sendKeys(details.get(0));
	 * lastName.sendKeys(details.get(1)); userEmail.sendKeys(details.get(2));
	 * age.sendKeys(details.get(3)); salary.sendKeys(details.get(4));
	 * department.sendKeys(details.get(5)); }
	 */

	// fill details to add page
	public void fillDetails(String fName, String lName, String email, String ageVal, String salaryVal, String deptVal) {
		firstName.clear();
		firstName.sendKeys(fName);

		lastName.clear();
		lastName.sendKeys(lName);

		userEmail.clear();
		userEmail.sendKeys(email);

		age.clear();
		age.sendKeys(ageVal);

		salary.clear();
		salary.sendKeys(salaryVal);

		department.clear();
		department.sendKeys(deptVal);
	}

	// to click submit button
	public void clickSubmitButton() {
		clickSubmitButton.click();
	}

	// to check if user is added
	public boolean toVerifyUserAdded(String expectedUser) {
		boolean isuserPresent = firstColList.stream().anyMatch(s -> s.getText().equalsIgnoreCase(expectedUser));
		return isuserPresent;
	}

	// to get first name edit box
	public By getEditButtonByFirstName(String firstName) {
		return By.xpath("//div[contains(@class,'rt-tbody')]//div[@class='rt-tr-group']"
				+ "[.//div[@class='rt-td' and normalize-space(text())='" + firstName + "']]" + "//span[@title='Edit']");
	}

	// to edit row using firstname
	public void toEditWithFirstname(String firstName) {
		WebElement editButton = elementToBeClickable(getEditButtonByFirstName(firstName));
		scrollToCenter(editButton);
		waitToClick(editButton);
	}

	// to clear email,age field and send text
	public void clearAndSendAgeEmail(String Email, String Age) {
		userEmail.clear();
		userEmail.sendKeys(Email);
		age.clear();
		age.sendKeys(Age);
	}

	// Wait for the dialog to close and the updated row to be visible
	public void waitToDialogToClose() {
		invisibilityOfElementLocated(updatedRow);
	}

	// to getUpdatedEmail by first name
	public String getUpdatedEmail(String firstName) {
		List<String> editedEmail = firstColList.stream().filter(s -> s.getText().equalsIgnoreCase(firstName))
				.map(s -> getEmailDetails(s)).collect(Collectors.toList());
		return editedEmail.get(0);
	}

	// to getUpdatedAge by first name
	public String getUpdatedAge(String firstName) {
		List<String> editedAge = firstColList.stream().filter(s -> s.getText().equalsIgnoreCase(firstName))
				.map(s -> getAgeDetails(s)).collect(Collectors.toList());
		return editedAge.get(0);
	}

	// to get text from email filed
	public static String getEmailDetails(WebElement s) {
		String updatedEmail = s.findElement(By.xpath("following-sibling::div[3]")).getText();
		return updatedEmail;
	}

	// to get text from age filed
	public static String getAgeDetails(WebElement s) {
		String updatedAge = s.findElement(By.xpath("following-sibling::div[2]")).getText();
		return updatedAge;
	}

	// to get first name delete box
	public WebElement getDeleteButtonByFirstName(String firstName) {
		return driver.findElement(By.xpath("//div[contains(@class,'rt-tbody')]//div[@class='rt-tr-group']"
				+ "[.//div[@class='rt-td' and normalize-space(text())='" + firstName + "']]"
				+ "//span[@title='Delete']"));
	}

	// to delete row using firstname
	public void deleteRecord(String firstName) {
		WebElement deleteButton = getDeleteButtonByFirstName(firstName);
		deleteButton.click();
	}

	// Wait for page refresh to complete
	public void waitToRefreshPage() {
		presenceOfElementLocated(refreshedTable);
	}

	// to check if user is deleted
	public boolean verifyDeletedRecord(String FirstName) {
		boolean isDeleted = firstColListRefresh.stream().anyMatch(s -> s.getText().equalsIgnoreCase(FirstName));
		return isDeleted;
		// Assert.assertFalse(isDeleted,"User not deleted");
	}

}
