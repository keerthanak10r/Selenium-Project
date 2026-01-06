package Selenium.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.RadioButtonPage;

public class RadioButtonDP extends BaseTest {

	String expectedImp = "Impressive";

	@Test
	public void testRadioButton() throws IOException {

		launchApplication();
		RadioButtonPage radio = new RadioButtonPage(driver);
		radio.clickRadioPage();
		radio.clickRadioImp();
		radio.verifyImpressiveIsSelected(expectedImp);
	}
}
