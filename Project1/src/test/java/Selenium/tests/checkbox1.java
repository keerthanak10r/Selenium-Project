package Selenium.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class checkbox1 {

	public static void main(String[] args) throws InterruptedException {

		/*
		 * String[] arr=
		 * {"You have selected :","home","desktop","notes","commands","documents",
		 * "workspace"
		 * ,"react","angular","veu","office","public","private","classified","general",
		 * "downloads", "wordFile","excelFile"};
		 */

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

		// to click check box page
		driver.findElement(By.xpath("//span[contains(.,'Check Box')]")).click();
		/*
		 * //to check home dir WebElement
		 * checkbox=driver.findElement(By.cssSelector(".rct-checkbox"));
		 * checkbox.click();
		 * 
		 * //to expand
		 * driver.findElement(By.cssSelector("button[title='Expand all']")).click();
		 * 
		 * 
		 * //to verify all folders are selected List<WebElement>homeEle=
		 * driver.findElements(By.xpath("//div[@id='result']/span")); for (int i
		 * =0;i<homeEle.size();i++) { //System.out.println(homeEle.get(i).getText());
		 * String actarr=homeEle.get(i).getText(); Assert.assertEquals(actarr,arr[i]); }
		 * 
		 * //to collapse from
		 * driver.findElement(By.cssSelector("button[title='Collapse all']")).click();
		 */

		// to expand
		WebElement expand = driver.findElement(By.cssSelector("button[title='Expand all']"));
		WebDriverWait waitss = new WebDriverWait(driver, Duration.ofSeconds(10));
		waitss.until(ExpectedConditions.elementToBeClickable(expand)).click();
		// driver.findElement(By.cssSelector("button[title='Expand all']")).click();

		String[] expfolder = { "You have selected :", "notes", "veu", "general", "excelFile" };

		// click on Notes
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		WebElement Notes = driver.findElement(By.xpath("(//span[contains(text(),'Notes')])[1]"));
		js1.executeScript("arguments[0].scrollIntoView(true);", Notes);
		Thread.sleep(500);
		js1.executeScript("arguments[0].click();", Notes);

		// click on venu
		WebElement venu = driver.findElement(By.xpath("(//span[@class='rct-node-icon'])[9]"));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.elementToBeClickable(venu)).click();
		// driver.findElement(By.xpath("(//span[@class='rct-node-icon'])[9]")).click();

		// click on general

		WebElement general = driver.findElement(By.xpath("(//span[contains(text(),'General')])[1]"));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", general);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", general);

		// click on excel
		WebElement excel = driver.findElement(By.xpath("(//span[contains(text(),'Excel File.doc')])[1]"));
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait3.until(ExpectedConditions.elementToBeClickable(excel)).click();
		// driver.findElement(By.xpath("(//span[contains(text(),'Excel
		// File.doc')])[1]")).click();

		// to verify few folders are selected
		List<WebElement> fewFolders = driver.findElements(By.cssSelector("#result span"));
		Assert.assertEquals(fewFolders.size(), expfolder.length);
		for (int i = 0; i < fewFolders.size(); i++) {
			String actfolder = fewFolders.get(i).getText();
			// System.out.println(fewFolders.get(i).getText());
			Assert.assertEquals(actfolder, expfolder[i]);
		}

		// to collapse from
		driver.findElement(By.cssSelector("button[title='Collapse all']")).click();

	}
	// -----------------------------------------------------------------------------------

}
