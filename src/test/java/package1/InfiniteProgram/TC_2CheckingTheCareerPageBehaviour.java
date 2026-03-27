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
public class TC_2CheckingTheCareerPageBehaviour extends BaseClass{
	@Test(retryAnalyzer=RetryLogic.class)
	public void launch() throws InterruptedException {
		SoftAssert s1=new SoftAssert();
		Reporter.log("Browser Luanched Successfully");
		Homepage homepage =new Homepage(driver);
		homepage.openingTheWebsite();
		Reporter.log("Infinite Site was opened Successfully");
		homepage.careersClick();
		s1.assertEquals(driver.getTitle(), "Careers at Infinite | Explore Job Opportunities & Build Your Future");
		Reporter.log("Career click is Successfully");
	CareerPage careerpage=new CareerPage(driver);
		careerpage.exploreCurrentOpeningsButtonClick();
		//s1.assertEquals(driver.getTitle(), "Search Jobs at Infinite Computer Solutions");
		Reporter.log("Current Openings click is Successfully");
		Thread.sleep(3000);
		
		careerpage.testimonialsRightArrowClick();
		Reporter.log("Testimonials right click is Successfully");
		careerpage.testimonialsLeftArrowClick();
		Reporter.log("Testimonials left click is Successfully");
		Thread.sleep(2000);
		careerpage.submitYourResumeButtonClick();
		Reporter.log("Submit Your resume click is Successfully");
		//s1.assertEquals(driver.getTitle(), "Search Jobs at Infinite Computer Solutions");
		
				s1.assertAll();
				Reporter.log("Testcase2 passed with Assertion");
		

}
}
