package package1.InfiniteProgram;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CareerPage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	public  CareerPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@class='elementor-button elementor-button-link elementor-size-sm __mPS2id']")
	private WebElement currentJobOpeningsButton;
	
	@FindBy(xpath="//div[@class='elementor-swiper-button elementor-swiper-button-next']")
	private WebElement testimonialsRightArrow;
	
	@FindBy(xpath="//div[@class='elementor-swiper-button elementor-swiper-button-prev']")
	private WebElement testimonialsLeftArrow;
	
	//@FindBy(xpath="//div[@class='swiper-slide']")
	//private WebElement testimonials;
	
@FindBy(xpath="(//a[@class='elementor-button elementor-button-link elementor-size-sm __mPS2id'])[2]")
	private WebElement submitYourResumeButton;
	
	
	
	public void exploreCurrentOpeningsButtonClick() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfAllElements(currentJobOpeningsButton));
		currentJobOpeningsButton.click();
		
	}
	
	public void testimonialsRightArrowClick() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(testimonialsRightArrow));
		testimonialsRightArrow.click();
		Thread.sleep(1000);
		testimonialsRightArrow.click();
		Thread.sleep(1000);
		testimonialsRightArrow.click();
		Thread.sleep(1000);
	}
	public void testimonialsLeftArrowClick() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(testimonialsLeftArrow));
		testimonialsLeftArrow.click();
		Thread.sleep(1000);
		testimonialsLeftArrow.click();
		Thread.sleep(1000);
		testimonialsLeftArrow.click();
		Thread.sleep(1000);
	}
	public void submitYourResumeButtonClick() throws InterruptedException {
		wait.until(ExpectedConditions.visibilityOfAllElements(submitYourResumeButton));
		submitYourResumeButton.click();
		
	
	}
	
}
