package Selenium.tests;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.TextBoxPage;

public class TextBoxDP extends BaseTest {

	@DataProvider(name = "userDetailsProvider")
	public Object[][] userDetailsProvider() {
		return new Object[][] { {
				// Input values
				"Keerthana", "keerthana@gmail.com", "No 10, 3rd main road , Krishnanagar , bangalore-560080",
				"No 10, 3rd main road Chennai-569833",

				// Expected values
				Arrays.asList("Keerthana", "keerthana@gmail.com",
						"No 10, 3rd main road , Krishnanagar , bangalore-560080",
						"No 10, 3rd main road Chennai-569833") },
				// Add more datasets
				{ "Keerthana K", "keerthana.k@example.com", "Bengaluru, KA 560080", "Chennai, TN 569833", Arrays.asList(
						"Keerthana K", "keerthana.k@example.com", "Bengaluru, KA 560080", "Chennai, TN 569833") } };
	}

	@Test(dataProvider = "userDetailsProvider")
	public void testTextBox(String fullName, String email, String currentAddress, String permanentAddress,
			List<String> expectedUserDetails) throws IOException {

		launchApplication();
		TextBoxPage textBox = new TextBoxPage(driver);

		textBox.clickTextBoxPage();

		// Fill using data-provider values
		textBox.fillTextBoxPage(fullName, email, currentAddress, permanentAddress);
		textBox.clickSubmitButton();

		// Capture actual details from the page
		List<String> actualUserDetails = textBox.getUserDetails();

		System.out.println("actual   " + actualUserDetails);
		System.out.println("expected " + expectedUserDetails);

		// assert
		Assert.assertEquals(actualUserDetails, expectedUserDetails, "User details mismatch!");
	}

}
