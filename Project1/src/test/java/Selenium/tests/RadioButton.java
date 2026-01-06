package Selenium.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RadioButton {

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

		// click radio button page
		driver.findElement(By.xpath("//span[contains(.,'Radio Button')]")).click();

		// to radio button impressive

		WebElement radio = driver.findElement(By.id("impressiveRadio"));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", radio);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);

		// to verify if its selected

		String expectedImp = "Impressive";
		String successmsg = driver.findElement(By.cssSelector(".mt-3")).getText();
		String[] successMsg = successmsg.split(" ");
		if (radio.isSelected()) {
			System.out.println("Radio button was successfully selected.");
			Assert.assertEquals(successMsg[3], expectedImp);

		} else {
			System.out.println("Radio button was not selected.");
		}
	}

}
