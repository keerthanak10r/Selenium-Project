package Selenium.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.DynamicPropertiesPage;

public class DynamicPropertiesDP extends BaseTest {

	@DataProvider(name = "dynamicPropertiesProvider")
	public Object[][] dynamicPropertiesProvider() {
		return new Object[][] { { true, true, "rgba(220, 53, 69, 1)" } };
	}

	@Test(dataProvider = "dynamicPropertiesProvider")
	public void testDynamicPropertiesSequentially(boolean expectedEnabled, boolean expectedVisible,
			String expectedFinalColor) throws IOException {

		launchApplication();
		DynamicPropertiesPage dynamic = new DynamicPropertiesPage(driver);

		// Navigate to Dynamic Properties
		dynamic.clickDynamicPage();

		// Wait for dynamic behaviors to complete
		dynamic.waitForAllChanges();

		// verify all
		Assert.assertEquals(dynamic.isButtonEnabled(), expectedEnabled,
				"EnableAfter button should be enabled after wait.");

		Assert.assertEquals(dynamic.isVisibleAfterDisplayed(), expectedVisible,
				"VisibleAfter element should be displayed after wait.");

		Assert.assertEquals(dynamic.getFinalColor(), expectedFinalColor,
				"Color should match the expected final RGBA value.");
	}

}
