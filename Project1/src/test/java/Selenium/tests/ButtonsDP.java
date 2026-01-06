package Selenium.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.ButtonsPage;

public class ButtonsDP extends BaseTest {

	@DataProvider(name = "buttonsProvider")
	public Object[][] buttonsProvider() {
		return new Object[][] {
				{ "You have done a double click", "You have done a right click", "You have done a dynamic click" } };
	}

	@Test(dataProvider = "buttonsProvider")
	public void testButtonsSequentially(String expectedDoubleClickMsg, String expectedRightClickMsg,
			String expectedClickMeMsg) throws IOException {
		// Open
		launchApplication();

		// Navigate and perform actions
		ButtonsPage button = new ButtonsPage(driver);
		button.clickButtonPage();

		// --- Double Click ---
		button.clickDoubleClickButton();
		String actualDoubleClickMsg = button.verifyDoubleClicked();
		Assert.assertEquals(actualDoubleClickMsg, expectedDoubleClickMsg, "Double click message mismatch!");

		// --- Right Click ---
		button.clickRightClickButton();
		String actualRightClickMsg = button.verifyRightClicked();
		Assert.assertEquals(actualRightClickMsg, expectedRightClickMsg, "Right click message mismatch!");

		// --- Click Me ----
		button.clickButton();
		String actualClickMeMsg = button.verifyClickedButton();
		Assert.assertEquals(actualClickMeMsg, expectedClickMeMsg, "'Click Me' message mismatch!");

	}

}
