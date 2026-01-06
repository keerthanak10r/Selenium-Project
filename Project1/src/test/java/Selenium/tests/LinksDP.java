package Selenium.tests;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Selenium.TestComponents.BaseTest;
import Selenium.pageObjects.LinksPage;

public class LinksDP extends BaseTest {

	 @DataProvider(name = "linksProvider")
	    public Object[][] linksProvider() {
	        return new Object[][]{
	            {
	                "https://demoqa.com",
	                "201", "Created",
	                "204", "No Content",
	                "301", "Moved Permanently",
	                "400", "Bad Request",
	                "401", "Unauthorized",
	                "403", "Forbidden",
	                "404", "Not Found"
	            }
	        };
	    }
	 
	 @Test(dataProvider = "linksProvider")
	    public void testLinksSequentially(String expectedBaseUrl,
	                                      String createdStatus, String createdText,
	                                      String noContentStatus, String noContentText,
	                                      String movedStatus, String movedText,
	                                      String badRequestStatus, String badRequestText,
	                                      String unauthorizedStatus, String unauthorizedText,
	                                      String forbiddenStatus, String forbiddenText,
	                                      String notFoundStatus, String notFoundText) throws IOException
	              {

	            // Launch 
	            launchApplication();
	            LinksPage link = new LinksPage(driver);

	            // Navigate to Links page
	            link.clickLinksPage();

	            // --- Navigation links ---
	            link.openHomeLinkAndValidate(expectedBaseUrl);
	            link.openHome1LinkAndValidate(expectedBaseUrl);

	            // --- API links & response validations ---
	            link.clickCreatedLink();
	            link.validateResponseMsg(createdStatus, createdText);

	            link.clickNoContentLink();
	            link.validateResponseMsg(noContentStatus, noContentText);

	            link.clickMovedLink();
	            link.validateResponseMsg(movedStatus, movedText);

	            link.clickBadRequestLink();
	            link.validateResponseMsg(badRequestStatus, badRequestText);

	            link.clickUnauthorizedLink();
	            link.validateResponseMsg(unauthorizedStatus, unauthorizedText);

	            link.clickForbiddenLink();
	            link.validateResponseMsg(forbiddenStatus, forbiddenText);

	            link.clickNotFoundLink();
	            link.validateResponseMsg(notFoundStatus, notFoundText);

	        
	    }
}
