package Selenium.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Buttons {

	public static void main(String[] args) {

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

		// to click buttons page
		driver.findElement(By.xpath("//span[contains(.,'Buttons')]")).click();

		// to click double click button
		WebElement doubleClickButton = driver.findElement(By.id("doubleClickBtn"));

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.elementToBeClickable(doubleClickButton));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", doubleClickButton);

		// Initialize the Actions class
		Actions actions = new Actions(driver);

		// Perform the double-click action on the element
		actions.moveToElement(doubleClickButton).pause(Duration.ofMillis(100)).doubleClick().perform();

		// to verify if its double clicked
		WebElement messageElement = driver.findElement(By.id("doubleClickMessage"));
		String message = messageElement.getText();
		System.out.println("Message after double click: " + message);

		// to click right click button
		WebElement rightClickMeButton = driver.findElement(By.id("rightClickBtn"));
		wait1.until(ExpectedConditions.elementToBeClickable(rightClickMeButton));
		actions.moveToElement(rightClickMeButton).pause(Duration.ofMillis(100)).contextClick().perform();

		// to verify right click button
		WebElement messageRightElement = driver.findElement(By.id("rightClickMessage"));
		String message1 = messageRightElement.getText();
		System.out.println("Message after right click: " + message1);

		// to click Click Me button
		WebElement clickMeButton = driver.findElement(By.xpath("//button[text()='Click Me']"));
		wait1.until(ExpectedConditions.elementToBeClickable(clickMeButton));
		((JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});", clickMeButton);

		actions.click(clickMeButton).perform();

		// to verify click me button
		WebElement messageClickMeElement = driver.findElement(By.id("dynamicClickMessage"));
		String message2 = messageClickMeElement.getText();
		System.out.println("Message after click me: " + message2);

	}

}
