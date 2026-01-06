package Selenium.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class WebTables {

	public static void main(String[] args) throws InterruptedException {

		// to initialize driver and launch browser with url
		WebDriver driver = new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/");

		// wait for elements and click on elements
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='category-cards']/div[1]")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
		wait.until(ExpectedConditions.elementToBeClickable(ele)).click();

		List<String> details = new ArrayList<>(
				Arrays.asList("Ram", "Hande", "Ram@gmail.com", "25", "100000", "Finance"));

		// click web tables page
		driver.findElement(By.xpath("//span[contains(.,'Web Tables')]")).click();

		// click on add button
		driver.findElement(By.id("addNewRecordButton")).click();

		// fill details to add
		driver.findElement(By.id("firstName")).sendKeys(details.get(0));
		driver.findElement(By.id("lastName")).sendKeys(details.get(1));
		driver.findElement(By.id("userEmail")).sendKeys(details.get(2));
		driver.findElement(By.id("age")).sendKeys(details.get(3));
		driver.findElement(By.id("salary")).sendKeys(details.get(4));
		driver.findElement(By.id("department")).sendKeys(details.get(5));
		driver.findElement(By.cssSelector("#submit")).click();

		// to get all text from first col
		List<WebElement> firstColList = driver.findElements(By.xpath("//div[@role='gridcell'][1]"));

		// to check if user is added
		boolean isuserPresent = firstColList.stream().anyMatch(s -> s.getText().equalsIgnoreCase("ram"));
		Assert.assertTrue(isuserPresent);

		// to edit row using firstname
		// div[contains(@class,'rt-tbody')]//div[@class='rt-tr-group'][.//div[@class='rt-td'
		// and normalize-space(text())="Cierra"]]//span[@title='Edit']

		WebElement edit = driver.findElement(By.xpath(
				"//div[contains(@class,'rt-tbody')]//div[@class='rt-tr-group'][.//div[@class='rt-td' and normalize-space(text())='Ram']]//span[@title='Edit']"));
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView({block:'center'});", edit);
		wait.until(ExpectedConditions.elementToBeClickable(edit)).click();

		// clear and send text
		driver.findElement(By.id("userEmail")).clear();
		driver.findElement(By.id("userEmail")).sendKeys("ramupdated@gamil.com");
		driver.findElement(By.id("age")).clear();
		driver.findElement(By.id("age")).sendKeys("45");
		driver.findElement(By.cssSelector("#submit")).click();

		// Wait for the dialog to close and the updated row to be visible
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.modal-content")));

		// to check if edit details are added
		List<String> editedEmail = firstColList.stream().filter(s -> s.getText().equalsIgnoreCase("ram"))
				.map(s -> getEmailDetails(s)).collect(Collectors.toList());
		Assert.assertEquals("ramupdated@gamil.com", editedEmail.get(0));

		List<String> editedAge = firstColList.stream().filter(s -> s.getText().equalsIgnoreCase("ram"))
				.map(s -> getAgeDetails(s)).collect(Collectors.toList());
		Assert.assertEquals("45", editedAge.get(0));

		// to delete row using firstname
		WebElement delete = driver.findElement(By.xpath(
				"//div[contains(@class,'rt-tbody')]//div[@class='rt-tr-group'][.//div[@class='rt-td' and normalize-space(text())='Ram']]//span[@title='Delete']"));
		delete.click();

		// Wait for page refresh to complete
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
		By table = By.xpath("//div[@role='gridcell']");
		wait3.until(ExpectedConditions.presenceOfElementLocated(table));

		// Re-locate the first column cells after refresh
		List<WebElement> firstColListRefresh = driver.findElements(By.xpath("//div[@role='gridcell'][1]"));

		// to check if user is deleted
		boolean isDeleted = firstColListRefresh.stream().anyMatch(s -> s.getText().equalsIgnoreCase("ram"));
		Assert.assertFalse(isDeleted, "User not deleted");

	}

	public static String getEmailDetails(WebElement s) {
		String updatedEmail = s.findElement(By.xpath("following-sibling::div[3]")).getText();
		return updatedEmail;
	}

	public static String getAgeDetails(WebElement s) {
		String updatedAge = s.findElement(By.xpath("following-sibling::div[2]")).getText();
		return updatedAge;
	}

}
