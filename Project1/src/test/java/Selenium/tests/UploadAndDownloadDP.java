package Selenium.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.UploadAndDownloadPage;

public class UploadAndDownloadDP extends BaseTest {

	@DataProvider(name = "uploadDownloadProvider")
	public Object[][] uploadDownloadProvider() {
		return new Object[][] { {
				// Absolute path to a file that exists on your machine
				"C:\\Users\\keerthana.k\\Downloads\\sampleFile.jpeg",
				// What the page displays after upload
				"C:\\fakepath\\sampleFile.jpeg" } };
	}

	@Test(dataProvider = "uploadDownloadProvider")
	public void testUploadAndDownloadSequentially(String absoluteFilePath, String expectedDisplayedPath)
			throws IOException {

		launchApplication();

		// Navigate to Upload & Download page
		UploadAndDownloadPage uploadPage = new UploadAndDownloadPage(driver);
		uploadPage.clickUploadAndDownloadPage();

		// upload
		String actualDisplayedPath = uploadPage.uploadFile(absoluteFilePath, expectedDisplayedPath);

		// Verify upload
		Assert.assertEquals(actualDisplayedPath, expectedDisplayedPath, "Uploaded file path mismatch! Expected: "
				+ expectedDisplayedPath + " | Actual: " + actualDisplayedPath);

		// download and verify
		uploadPage.downloadFile();
	}

}
