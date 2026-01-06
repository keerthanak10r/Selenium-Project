package Selenium.pageObjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class CheckBoxPage extends AbstractComponent {
	WebDriver driver;

	public CheckBoxPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Check Box')]")
	WebElement CheckBoxButton;

	// to get selected folders
	@FindBy(css = "#result span.text-success")
	List<WebElement> selectedFolders;

	// Expand all button
	@FindBy(css = "button[title='Expand all']")
	WebElement expandAllButton;

	// click check box page
	public void clickCheckBoxPage() {
		CheckBoxButton.click();
	}

	// Expand all folders
	public void expandAllFolders() {
		waitForElementToBeVisible(expandAllButton);
		scrollToCenter(expandAllButton);
		clickJS(expandAllButton);
	}

	// to select checkbox by text
	public void clickChildCheckbox(String parentFolder, String childFolder) {
		String xpath = "//span[normalize-space()='" + parentFolder + "']/ancestor::li[1]" + "//span[normalize-space()='"
				+ childFolder + "']/parent::label/span[contains(@class,'rct-checkbox')]";

		WebElement checkbox = driver.findElement(By.xpath(xpath));
		scrollToCenter(checkbox);
		clickJS(checkbox);
	}

	// Get selected checkboxes from result panel
	public List<String> getSelectedCheckboxes() {
		return selectedFolders.stream().map(e -> e.getText().trim()).collect(Collectors.toList());
	}

	// Verify expected checkboxes are selected
	public void verifySelectedCheckboxes(String... expectedChildren) {
		List<String> selected = getSelectedCheckboxes();
		for (String child : expectedChildren) {
			if (selected.contains(child)) {
				System.out.println(child + " selected");
			} else {
				System.out.println(child + " NOT selected");
			}
		}
	}
}
