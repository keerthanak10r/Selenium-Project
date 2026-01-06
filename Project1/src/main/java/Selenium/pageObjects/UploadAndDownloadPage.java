package Selenium.pageObjects;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Selenium.AbstractComponents.AbstractComponent;

public class UploadAndDownloadPage extends AbstractComponent {
	WebDriver driver;

	public UploadAndDownloadPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(.,'Upload and Download')]")
	WebElement clickUploadAndDownloadButton;

	@FindBy(id = "uploadFile")
	WebElement uploadButton;

	@FindBy(id = "downloadButton")
	WebElement downloadButton;

	// to click upload page
	public void clickUploadAndDownloadPage() {
		scrollToCenter(clickUploadAndDownloadButton);
		clickJS(clickUploadAndDownloadButton);
	}

	// to upload a file
	public String uploadFile(String filePath, String expectedFile) {
		uploadButton.sendKeys(filePath);
		String actualFile = driver.findElement(By.id("uploadedFilePath")).getText();
		System.out.println("Uploaded file path displayed: " + actualFile);
		// String expectedFile = "C:\\fakepath\\sampleFile.jpeg";
		if (actualFile.equals(expectedFile)) {
			System.out.println("Upload successful. File name matches expected.");
		} else {
			System.out.println("Upload failed. Expected: " + expectedFile + " | Actual: " + actualFile);
		}
		return actualFile;
	}

	public void downloadFile() {

		downloadButton.click();

		// Download directory (configured in ChromeOptions)
		String downloadDir = System.getProperty("user.dir"); // current project folder
		Path filePath = Paths.get(downloadDir, "sampleFile.jpeg");

		// Wait for file to appear (simple loop)
		int waitTime = 20; // seconds
		while (waitTime > 0) {
			if (filePath.toFile().exists()) {
				System.out.println("File downloaded successfully: " + filePath);
				return;
			}
			try {
				Thread.sleep(1000);
			} catch (InterruptedException ignored) {
			}
			waitTime--;
		}
		System.out.println(" File not found in: " + filePath);
	}
}
