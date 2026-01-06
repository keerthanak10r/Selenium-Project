package Selenium.tests;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Selenium.pageObjects.BrokenLinksPage;
import Selenium.pageObjects.ButtonsPage;
import Selenium.pageObjects.CheckBoxPage;
import Selenium.pageObjects.DynamicPropertiesPage;
import Selenium.pageObjects.LandingPage;
import Selenium.pageObjects.LinksPage;
import Selenium.pageObjects.RadioButtonPage;
import Selenium.pageObjects.TextBoxPage;
import Selenium.pageObjects.UploadAndDownloadPage;
import Selenium.pageObjects.WebTablePage;

public class All {
	List<String> expectedUserDetails = new ArrayList<>(List.of("Keerthana", "keerthana@gmail.com",
			"No 10, 3rd main road , Krishnanagar , bangalore-560080", "No 10, 3rd main road Chennai-569833"));

	String doubleClickedMsg = "You have done a double click";
	String rightClickedMsg = "You have done a right click";
	String ClickedMsg = "You have done a dynamic click";

	WebDriver driver;

	@BeforeMethod
	public void setup() {

		HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
		chromePrefs.put("profile.default_content_settings.popups", 0);
		chromePrefs.put("download.default_directory", System.getProperty("user.dir"));
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", chromePrefs);
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		LandingPage page = new LandingPage(driver);
		page.goTo();
		page.clickElements();

	}

	@Test
	public void testBox() throws InterruptedException, MalformedURLException, IOException {

		TextBoxPage textBox = new TextBoxPage(driver);
		textBox.clickTextBoxPage();
		// textBox.fillTextBoxPage();
		textBox.clickSubmitButton();
		List<String> actualUserDetails = textBox.getUserDetails();
		System.out.println("actual " + actualUserDetails);
		System.out.println("expected " + expectedUserDetails);
		Assert.assertEquals(actualUserDetails, expectedUserDetails);

		CheckBoxPage checkbox = new CheckBoxPage(driver);
		checkbox.clickCheckBoxPage();
		checkbox.expandAllFolders();
		checkbox.clickChildCheckbox("Desktop", "Notes");
		checkbox.clickChildCheckbox("Documents", "Veu");
		checkbox.clickChildCheckbox("Office", "General");
		checkbox.clickChildCheckbox("Downloads", "Excel File.doc");
		checkbox.verifySelectedCheckboxes("notes", "veu", "general", "excelFile");

		RadioButtonPage radio = new RadioButtonPage(driver);
		radio.clickRadioPage();
		radio.clickRadioImp();
		radio.verifyImpressiveIsSelected("Impressive");

		WebTablePage web = new WebTablePage(driver);
		web.clickSubmitPage();

		web.clickAddButton();
		// web.fillDetails();
		// web.clickSubmitButton();

		// boolean result = web.toVerifyUserAdded();
		// Assert.assertTrue(result);

		web.getEditButtonByFirstName("Ram");
		web.toEditWithFirstname("Ram");
		web.clearAndSendAgeEmail("ramupdated@gamil.com", "45");
		web.clickSubmitButton();

		web.waitToDialogToClose();

		String updatedEmail = web.getUpdatedEmail("Ram");
		Assert.assertEquals(updatedEmail, "ramupdated@gamil.com");

		String updatedAge = web.getUpdatedAge("Ram");
		Assert.assertEquals(updatedAge, "45");

		web.getDeleteButtonByFirstName("Ram");
		web.deleteRecord("Ram");
		web.waitToRefreshPage();
		boolean isDeleted = web.verifyDeletedRecord("Ram");
		Assert.assertFalse(isDeleted, "User not deleted");

		ButtonsPage button = new ButtonsPage(driver);
		button.clickButtonPage();
		button.clickDoubleClickButton();
		String actualDoubleClickMsg = button.verifyDoubleClicked();
		Assert.assertEquals(actualDoubleClickMsg, doubleClickedMsg);
		button.clickRightClickButton();
		String actualRightClickMsg = button.verifyRightClicked();
		Assert.assertEquals(actualRightClickMsg, rightClickedMsg);
		button.clickButton();
		String actualClickMeMsg = button.verifyClickedButton();
		Assert.assertEquals(actualClickMeMsg, ClickedMsg);

		LinksPage link = new LinksPage(driver);
		link.clickLinksPage();
		link.openHomeLinkAndValidate("https://demoqa.com");
		link.openHome1LinkAndValidate("https://demoqa.com");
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

		BrokenLinksPage broken = new BrokenLinksPage(driver);
		broken.clickBrokenLinksPage();
		broken.verifyImages();
		broken.validateLinks();

		UploadAndDownloadPage upload = new UploadAndDownloadPage(driver);
		upload.clickUploadAndDownloadPage();
		String actualFile = upload.uploadFile("C:\\Users\\keerthana.k\\Downloads\\sampleFile.jpeg",
				"C:\\fakepath\\sampleFile.jpeg");
		Assert.assertEquals("C:\\fakepath\\sampleFile.jpeg", actualFile);

		upload.downloadFile();

		DynamicPropertiesPage dynamic = new DynamicPropertiesPage(driver);
		dynamic.clickDynamicPage();

		dynamic.waitForAllChanges();

		Assert.assertTrue(dynamic.isButtonEnabled(), "Button should be enabled");
		Assert.assertTrue(dynamic.isVisibleAfterDisplayed(), "Element should be visible");
		Assert.assertEquals(dynamic.getFinalColor(), "rgba(220, 53, 69, 1)", "Color should be final red");

	}

}
