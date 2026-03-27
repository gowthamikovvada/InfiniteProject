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
public class TC_1HomePageCheck extends BaseClass{
	@Test(retryAnalyzer=RetryLogic.class)
	public void launch() throws InterruptedException {
		SoftAssert s1=new SoftAssert();
		Reporter.log("Browser Luanched Successfully");
		Homepage homepage =new Homepage(driver);
		homepage.openingTheWebsite();
		Reporter.log("Infinite Site was opened Successfully");
		homepage.hoverOverOnIndustries();
		Reporter.log("Hoverover on Industries is Successfully");
		homepage.hoverOverOnServices();
				Reporter.log("Services Hoverover is Successfully");
			homepage.hoverOverOnSolutions();
			Reporter.log("Solutions Hoverover is Successfully");
				homepage.hoverOverOnAboutUs();
				Reporter.log("AboutUs Hoverover is Successfully");
				homepage.careersClick();
				
				s1.assertEquals(driver.getTitle(), "Careers at Infinite | Explore Job Opportunities & Build Your Future");
				Reporter.log("Career click is Successfully");
				homepage.contactClick();
				s1.assertEquals(driver.getTitle(), "Contact | Infinite Computer Solutions");
				Reporter.log("ContactUs click is Successfully");
				Thread.sleep(3000);
				homepage.logoIconClick();
				s1.assertEquals(driver.getTitle(), "Infinite | Global Digital Engineering & IT Services");
				Reporter.log("LogoIcon click is Successfully");
				homepage.paginationBulletClick();
				Reporter.log("pagination click is Successfully");
				Thread.sleep(3000);
				homepage.previousArrowClick();
				Reporter.log("PreviousArrow click is Successfully");
				Thread.sleep(3000);
				homepage.nextArrowClick();
				Reporter.log("NextArrow click is Successfully");
				homepage.industryFocusHoverOver();
				Reporter.log("IndustryFocus HoverOver is Successfully");
				homepage.rightArrowClick();
				Reporter.log("Right arrow click is Successful");
				homepage.leftArrowClick();
				Reporter.log("Left arrow click is Successful");
				s1.assertAll();
				Reporter.log("Testcase1 passed with Assertion");
		

}
}
