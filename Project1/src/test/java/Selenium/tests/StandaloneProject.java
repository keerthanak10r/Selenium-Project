package Selenium.tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import Selenium.pageObjects.LandingPage;
import Selenium.pageObjects.TextBoxPage;

public class StandaloneProject {

	public static void main(String[] args) throws InterruptedException {

		// String[] userdetails= {"Keerthana","keerthana@gmail.com","No 10, 3rd main
		// road , Krishnanagar , bangalore-560080",
		// "No 10, 3rd main road , Krishnanagar , bangalore-560080"};

		// to initialize driver and launch browser with url
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		// driver.get("https://demoqa.com/");

		// wait for elements and click on elements
		/*
		 * WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		 * WebElement
		 * ele=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
		 * "//div[@class='category-cards']/div[1]"))); JavascriptExecutor js
		 * =(JavascriptExecutor)driver;
		 * js.executeScript("arguments[0].scrollIntoView({block:'center'});", ele);
		 * wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
		 */

		// click text box page
		/*
		 * driver.findElement(By.
		 * xpath("//ul[@class='menu-list']/li[contains(.,'Text Box')]")).click(); //fill
		 * details in textbox page and submit
		 * driver.findElement(By.id("userName")).sendKeys(userdetails[0]);
		 * driver.findElement(By.id("userEmail")).sendKeys(userdetails[1]);
		 * driver.findElement(By.cssSelector("#currentAddress")).sendKeys(userdetails[2]
		 * ); driver.findElement(By.cssSelector("textarea[id='permanentAddress']")).
		 * sendKeys(userdetails[3]);
		 */

		// to click submit
		/*
		 * WebDriverWait wait1= new WebDriverWait(driver,Duration.ofSeconds(10));
		 * WebElement
		 * submit=wait.until(ExpectedConditions.presenceOfElementLocated(By.id("submit")
		 * )); JavascriptExecutor js1 =(JavascriptExecutor)driver;
		 * js1.executeScript("arguments[0].scrollIntoView({block:'center'});", submit);
		 * wait1.until(ExpectedConditions.elementToBeClickable(submit)).click();
		 */

		// to verify the details
		/*
		 * List<WebElement> alltext=driver.findElements(By.
		 * xpath("//div[@class='border col-md-12 col-sm-12'] /p")); for(int i=0;
		 * i<alltext.size();i++) { System.out.println(alltext.get(i).getText());
		 * String[] exectedDetails=alltext.get(i).getText().split(":");
		 * exectedDetails[1].trim(); Assert.assertEquals(exectedDetails[1],
		 * userdetails[i]); }
		 */

		// ----------Completed Text Box -----------------------

		// calling from PO
		LandingPage page = new LandingPage(driver);
		page.goTo();
		page.clickElements();

		List<String> expectedUserDetails = new ArrayList<>(
				List.of("Keerthana", "keerthana@gmail.com", "No 10, 3rd main road , Krishnanagar , bangalore-560080",
						"No 10, 3rd main road , Krishnanagar , bangalore-560080"));

		TextBoxPage textBox = new TextBoxPage(driver);
		textBox.clickTextBoxPage();
		// textBox.fillTextBoxPage();
		textBox.clickSubmitButton();
		List<String> actualUserDetails = textBox.getUserDetails();
		Assert.assertEquals(actualUserDetails, expectedUserDetails);

	}

}
