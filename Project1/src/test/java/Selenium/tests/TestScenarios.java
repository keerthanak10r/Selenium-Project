package Selenium.tests;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.BrokenLinksPage;
import Selenium.pageObjects.ButtonsPage;
import Selenium.pageObjects.CheckBoxPage;
import Selenium.pageObjects.DynamicPropertiesPage;
import Selenium.pageObjects.LinksPage;
import Selenium.pageObjects.RadioButtonPage;
import Selenium.pageObjects.TextBoxPage;
import Selenium.pageObjects.UploadAndDownloadPage;
import Selenium.pageObjects.WebTablePage;

public class TestScenarios extends BaseTest {

	// ======= Test Data =======
	List<String> expectedUserDetails = new ArrayList<>(List.of("Keerthana", "keerthana@gmail.com",
			"No 10, 3rd main road , Krishnanagar , bangalore-560080", "No 10, 3rd main road Chennai-569833"));

	String doubleClickedMsg = "You have done a double click";
	String rightClickedMsg = "You have done a right click";
	String clickedMsg = "You have done a dynamic click";

	// ======= Tests =======

	@Test
	public void testTextBox() throws IOException {

		launchApplication();
		TextBoxPage textBox = new TextBoxPage(driver);

		textBox.clickTextBoxPage();
		// textBox.fillTextBoxPage();
		textBox.clickSubmitButton();

		List<String> actualUserDetails = textBox.getUserDetails();
		System.out.println("actual   " + actualUserDetails);
		System.out.println("expected " + expectedUserDetails);

		Assert.assertEquals(actualUserDetails, expectedUserDetails, "User details mismatch!");
	}

	@Test
	public void testCheckBox() throws IOException {

		launchApplication();
		CheckBoxPage checkbox = new CheckBoxPage(driver);
		checkbox.clickCheckBoxPage();
		checkbox.expandAllFolders();

		checkbox.clickChildCheckbox("Desktop", "Notes");
		checkbox.clickChildCheckbox("Documents", "Veu");
		checkbox.clickChildCheckbox("Office", "General");
		checkbox.clickChildCheckbox("Downloads", "Excel File.doc");

		checkbox.verifySelectedCheckboxes("notes", "veu", "general", "excelFile");
	}

	@Test
	public void testRadioButton() throws IOException {

		launchApplication();
		RadioButtonPage radio = new RadioButtonPage(driver);
		radio.clickRadioPage();
		radio.clickRadioImp();
		radio.verifyImpressiveIsSelected("Impressive");
	}

	@Test
	public void testWebTableCRUD() throws IOException {

		launchApplication();
		WebTablePage web = new WebTablePage(driver);
		web.clickSubmitPage();

		// Create
		web.clickAddButton();
		// web.fillDetails();
		web.clickSubmitButton();
		// boolean added = web.toVerifyUserAdded();
		// Assert.assertTrue(added, "User was not added to Web Table!");

		// Update
		web.getEditButtonByFirstName("Ram");
		web.toEditWithFirstname("Ram");
		web.clearAndSendAgeEmail("ramupdated@gamil.com", "45");
		web.clickSubmitButton();
		web.waitToDialogToClose();

		String updatedEmail = web.getUpdatedEmail("Ram");
		Assert.assertEquals(updatedEmail, "ramupdated@gamil.com", "Email not updated!");

		String updatedAge = web.getUpdatedAge("Ram");
		Assert.assertEquals(updatedAge, "45", "Age not updated!");

		// Delete
		web.getDeleteButtonByFirstName("Ram");
		web.deleteRecord("Ram");
		web.waitToRefreshPage();
		boolean isDeleted = web.verifyDeletedRecord("Ram");
		Assert.assertFalse(isDeleted, "User not deleted!");
	}

	@Test
	public void testButtons() throws IOException {

		launchApplication();
		ButtonsPage button = new ButtonsPage(driver);

		button.clickButtonPage();

		button.clickDoubleClickButton();
		String actualDoubleClickMsg = button.verifyDoubleClicked();
		Assert.assertEquals(actualDoubleClickMsg, doubleClickedMsg, "Double click message mismatch!");

		button.clickRightClickButton();
		String actualRightClickMsg = button.verifyRightClicked();
		Assert.assertEquals(actualRightClickMsg, rightClickedMsg, "Right click message mismatch!");

		button.clickButton();
		String actualClickMeMsg = button.verifyClickedButton();
		Assert.assertEquals(actualClickMeMsg, clickedMsg, "'Click Me' message mismatch!");
	}

	@Test
	public void testLinks() throws MalformedURLException, IOException {

		launchApplication();
		LinksPage link = new LinksPage(driver);
		link.clickLinksPage();

		// Navigation links
		link.openHomeLinkAndValidate("https://demoqa.com");
		link.openHome1LinkAndValidate("https://demoqa.com");

		// API links (status message validation)
		link.clickCreatedLink();
		link.validateResponseMsg("201", "Created");

		link.clickNoContentLink();
		link.validateResponseMsg("204", "No Content");

		link.clickMovedLink();
		link.validateResponseMsg("301", "Moved Permanently");

		link.clickBadRequestLink();
		link.validateResponseMsg("400", "Bad Request");

		link.clickUnauthorizedLink();
		link.validateResponseMsg("401", "Unauthorized");

		link.clickForbiddenLink();
		link.validateResponseMsg("403", "Forbidden");

		link.clickNotFoundLink();
		link.validateResponseMsg("404", "Not Found");
	}

	@Test
	public void testBrokenLinksAndImages() throws MalformedURLException, IOException {

		launchApplication();
		BrokenLinksPage broken = new BrokenLinksPage(driver);
		broken.clickBrokenLinksPage();

		// Image verification (naturalWidth)
		broken.verifyImages();

		// Link validation (SoftAssert in your page object)
		broken.validateLinks();
	}

	@Test
	public void testUploadAndDownload() throws InterruptedException, IOException {

		launchApplication();
		UploadAndDownloadPage upload = new UploadAndDownloadPage(driver);
		upload.clickUploadAndDownloadPage();

		// Upload
		String actualFile = upload.uploadFile("C:\\Users\\keerthana.k\\Downloads\\sampleFile.jpeg",
				"C:\\fakepath\\sampleFile.jpeg");
		Assert.assertEquals(actualFile, "C:\\fakepath\\sampleFile.jpeg", "Uploaded file path mismatch!");

		// Download (uses ChromeOptions download.default_directory = user.dir)
		upload.downloadFile();
	}

	@Test
	public void testDynamicProperties() throws IOException {

		launchApplication();
		DynamicPropertiesPage dynamic = new DynamicPropertiesPage(driver);
		dynamic.clickDynamicPage();

		dynamic.waitForAllChanges();

		Assert.assertTrue(dynamic.isButtonEnabled(), "Button should be enabled");
		Assert.assertTrue(dynamic.isVisibleAfterDisplayed(), "Element should be visible");
		Assert.assertEquals(dynamic.getFinalColor(), "rgba(220, 53, 69, 1)", "Color should be final red");

	}

}
