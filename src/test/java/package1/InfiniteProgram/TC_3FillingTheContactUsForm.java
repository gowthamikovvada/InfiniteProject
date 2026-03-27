package package1.InfiniteProgram;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.ListenersLogic;
import utility.RetryLogic;

@Listeners(ListenersLogic.class)
public class TC_3FillingTheContactUsForm extends BaseClass{
	@Test(retryAnalyzer=RetryLogic.class)
	public void launch() throws InterruptedException, EncryptedDocumentException, IOException {
		SoftAssert s1=new SoftAssert();
		Reporter.log("Browser Luanched Successful");
		Homepage homepage =new Homepage(driver);
		homepage.openingTheWebsite();
		Reporter.log("Infinite Site was opened Successful");
		homepage.contactClick();
		s1.assertEquals(driver.getTitle(), "Contact | Infinite Computer Solutions");
		Reporter.log("ContactUs click is Successfully");
	
		ContactUsPage contactuspage=new ContactUsPage(driver);
		contactuspage.fullNameFetch();
		contactuspage.titleFetch();
		contactuspage.emailFetch();
		contactuspage.organizationFetch();
		Reporter.log("Fetching the values from Excel sheet is Successful");
		
				s1.assertAll();
				Reporter.log("Testcase3 passed with Assertion");
		

}
}
