package package1.InfiniteProgram;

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
public class TC_4IndustriesHoverOverCheck extends BaseClass{
	@Test(retryAnalyzer=RetryLogic.class)
	public void launch() throws InterruptedException {
		
		Reporter.log("Browser Luanched Successfully");
		Homepage homepage =new Homepage(driver);
		homepage.openingTheWebsite();
		Reporter.log("Infinite Site was opened Successfully");
		homepage.hoverOverOnIndustries();
		Reporter.log("Hoverover on Industries is Successfully");
		homepage.hoverOverOnServices();
				Reporter.log("Services Hoverover is Successfully");
			Assert.assertEquals(driver.getTitle(),"Infinite | Global Digital Engineering & IT Services");
			
				
				Reporter.log("Testcase4 passed with Assertion");
		

}
}
