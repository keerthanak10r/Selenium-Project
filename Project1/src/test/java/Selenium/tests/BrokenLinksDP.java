package Selenium.tests;

import java.io.IOException;
import java.net.MalformedURLException;

import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.BrokenLinksPage;

public class BrokenLinksDP extends BaseTest {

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

}
