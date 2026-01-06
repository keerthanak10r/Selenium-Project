package Selenium.tests;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.CheckBoxPage;

public class CheckBoxDP extends BaseTest {

	@DataProvider(name = "checkboxSelectionsProvider")
	public Object[][] checkboxSelectionsProvider() {
		return new Object[][] { {
				// Selections to perform
				Arrays.asList(new String[] { "Desktop", "Notes" }, new String[] { "Documents", "Veu" },
						new String[] { "Office", "General" }, new String[] { "Downloads", "Excel File.doc" }),

				Arrays.asList("notes", "veu", "general", "excelFile") },
				{
						// Another dataset
						Arrays.asList(new String[] { "Documents", "React" }, new String[] { "Documents", "Angular" },
								new String[] { "Downloads", "Word File.doc" }),
						Arrays.asList("react", "angular", "wordFile") } };
	}

	@Test(dataProvider = "checkboxSelectionsProvider")
	public void testCheckBox(List<String[]> selections, List<String> expected) throws IOException {
		launchApplication();
		CheckBoxPage checkbox = new CheckBoxPage(driver);

		checkbox.clickCheckBoxPage();
		checkbox.expandAllFolders();

		// Click each requested parent-child checkbox
		for (String[] pair : selections) {
			String parent = pair[0];
			String child = pair[1];
			checkbox.clickChildCheckbox(parent, child);
		}

		// Read result panel
		List<String> actual = checkbox.getSelectedCheckboxes();

		System.out.println("Actual   : " + actual);
		System.out.println("Expected : " + expected);

		// Compare
		Assert.assertEquals(actual, expected, "Selected checkboxes mismatch!");

	}
}
