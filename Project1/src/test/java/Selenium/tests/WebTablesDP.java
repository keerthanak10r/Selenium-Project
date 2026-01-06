package Selenium.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.WebTablePage;

public class WebTablesDP extends BaseTest {

	@DataProvider(name = "webTableCrudProvider")
	public Object[][] webTableCrudProvider() {
		return new Object[][] { {
				// Create
				"Ram", "Hande", "Ram@gmail.com", "25", "100000", "Finance",
				// Operate on:
				"Ram",
				// Update to:
				"ramupdated@gamil.com", "45",
				// Expected after update:
				"ramupdated@gamil.com", "45" },
				{ "Kriya", "Hande", "Kriya@gmail.com", "40", "120000", "IT", "Kriya", "Kriyaupdated@example.com", "50",
						"Kriyaupdated@example.com", "50" } };
	}

	@Test(dataProvider = "webTableCrudProvider")
	public void testWebTableCRUD(String fName, String lName, String email, String age, String salary, String department,
			String firstNameToOperate, String newEmail, String newAge, String expectedEmail, String expectedAge)
			throws IOException {

		// Launch & navigate
		launchApplication();
		WebTablePage web = new WebTablePage(driver);
		web.clickSubmitPage();

		// --- Create ---
		web.clickAddButton();
		web.fillDetails(fName, lName, email, age, salary, department);
		web.clickSubmitButton();

		// verify user is added
		boolean added = web.toVerifyUserAdded(fName);
		Assert.assertTrue(added, "User was not added to Web Table! FirstName=" + fName);

		// --- Update ---
		web.getEditButtonByFirstName(firstNameToOperate);
		web.toEditWithFirstname(firstNameToOperate);
		web.clearAndSendAgeEmail(newEmail, newAge);
		web.clickSubmitButton();
		web.waitToDialogToClose();

		String updatedEmail = web.getUpdatedEmail(firstNameToOperate);
		Assert.assertEquals(updatedEmail, expectedEmail, "Email not updated for " + firstNameToOperate);

		String updatedAge = web.getUpdatedAge(firstNameToOperate);
		Assert.assertEquals(updatedAge, expectedAge, "Age not updated for " + firstNameToOperate);

		// --- Delete ---
		web.getDeleteButtonByFirstName(firstNameToOperate);
		web.deleteRecord(firstNameToOperate);
		web.waitToRefreshPage();

		boolean stillPresent = web.verifyDeletedRecord(firstNameToOperate);
		Assert.assertFalse(stillPresent, "User not deleted! FirstName=" + firstNameToOperate);
	}
}
