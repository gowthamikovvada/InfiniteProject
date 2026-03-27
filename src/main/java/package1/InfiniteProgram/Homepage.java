package package1.InfiniteProgram;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	public  Homepage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")
	private WebElement cookiesSelection;
	
	@FindBy(xpath="//ul[@class='mega-menu max-mega-menu mega-menu-horizontal']//li[@id='mega-menu-item-55294']")
	private WebElement industriesHoverOver;
	/*@FindBy(xpath="(//li[@id='mega-menu-item-55294']//a[@class='mega-menu-link'])")
	private List<WebElement> industriesHoverOverValues;*/
	@FindBy(xpath="//ul[@class='mega-menu max-mega-menu mega-menu-horizontal']//li[@id='mega-menu-item-55431']")
	private WebElement servicesHoverOver;
	/*@FindBy(xpath="(//li[@id='mega-menu-item-55431']//a[@class='mega-menu-link'])")
	private List<WebElement> servicesHoverOverValues;*/
	@FindBy(xpath="//ul[@class='mega-menu max-mega-menu mega-menu-horizontal']//li[@id='mega-menu-item-55432']")
	private WebElement solutionsHoverOver;
	/*@FindBy(xpath="(//li[@id='mega-menu-item-55432']//a[@class='mega-menu-link'])")
	private List<WebElement> solutionsHoverOverValues;*/
	@FindBy(xpath="//ul[@class='mega-menu max-mega-menu mega-menu-horizontal']//li[@id='mega-menu-item-55411']")
	private WebElement aboutUsHoverOver;
	/*@FindBy(xpath="(//li[@id='mega-menu-item-55411']//a[@class='mega-menu-link'])")
	private List<WebElement> aboutUsHoverOverValues;*/
	@FindBy(xpath="//ul[@class='mega-menu max-mega-menu mega-menu-horizontal']//li[@id='mega-menu-item-61186']")
	private WebElement careers;
	@FindBy(xpath="//span[text()='Contact Us']")
	private WebElement contactUsButton;
	@FindBy(xpath="//div[@class='elementor-widget-container']/a")
	private WebElement logoIcon;
	@FindBy(xpath="(//div[@class='swiper-pagination swiper-pagination-clickable swiper-pagination-bullets swiper-pagination-horizontal']/span)")
	private List<WebElement> paginationBulletButton;
	@FindBy(xpath="//div[@class='elementor-swiper-button elementor-swiper-button-prev']")
	private WebElement previousArrow;
	@FindBy(xpath="//div[@class='elementor-swiper-button elementor-swiper-button-next']")
	private WebElement nextArrow;
	@FindBy(xpath="(//div[@class='elementor-tabs-wrapper']/child::div[@class='elementor-tab-title elementor-tab-desktop-title'])")
	private List<WebElement> industryFocusHoverOver;
	@FindBy(xpath="//i[@class='fas fa-chevron-right']")
	private WebElement rightArrow;
	@FindBy(xpath="//i[@class='fas fa-chevron-left']")
	private WebElement leftArrow;
	
	public void openingTheWebsite() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(cookiesSelection));
			cookiesSelection.click();
			}
			catch(Exception e) {
				System.out.println("popup not displayed");
			}		
	}
	public void hoverOverOnIndustries() {
		wait.until(ExpectedConditions.elementToBeClickable(industriesHoverOver));
		Actions a1=new Actions(driver);
		a1.moveToElement(industriesHoverOver).perform();
	}
	public void hoverOverOnServices() {
		wait.until(ExpectedConditions.visibilityOfAllElements(servicesHoverOver));
		Actions a1=new Actions(driver);
		a1.moveToElement(servicesHoverOver).perform();

	}
	
	public void hoverOverOnSolutions() {
		wait.until(ExpectedConditions.visibilityOfAllElements(solutionsHoverOver));
		Actions a1=new Actions(driver);
		a1.moveToElement(solutionsHoverOver).perform();

	}
	public void hoverOverOnAboutUs() {
		wait.until(ExpectedConditions.visibilityOfAllElements(aboutUsHoverOver));
		Actions a1=new Actions(driver);
		a1.moveToElement(aboutUsHoverOver).perform();

	}
	
	
	public void careersClick() {
		wait.until(ExpectedConditions.elementToBeClickable(careers));
		careers.click();
	}
	public void contactClick() {
		wait.until(ExpectedConditions.elementToBeClickable(contactUsButton));
		contactUsButton.click();
	}
	public void logoIconClick() {
		wait.until(ExpectedConditions.elementToBeClickable(logoIcon));
		logoIcon.click();
	}
	public void paginationBulletClick() {
		wait.until(ExpectedConditions.visibilityOfAllElements(paginationBulletButton));
		for(int i=0;i<=paginationBulletButton.size()-1;i++) {
		paginationBulletButton.get(i).click();
		}
	}
		public void previousArrowClick() throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOfAllElements(previousArrow));	 
				previousArrow.click();	
				Thread.sleep(1000);
				previousArrow.click();
				Thread.sleep(1000);
	}
		public void nextArrowClick() throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOfAllElements(nextArrow));			 
			nextArrow.click();
			Thread.sleep(1000);
			nextArrow.click();
			Thread.sleep(1000);
			nextArrow.click();			
	}
		public void industryFocusHoverOver() throws InterruptedException  {
			wait.until(ExpectedConditions.visibilityOfAllElements(industryFocusHoverOver));
			Actions a1=new Actions(driver);
			for(int i=0;i<=industryFocusHoverOver.size()-1;i++) {
				a1.moveToElement(industryFocusHoverOver.get(i)).perform();
				Thread.sleep(1000);
			}
		}
		public void rightArrowClick() throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOfAllElements(rightArrow));	 
			rightArrow.click();	
			Thread.sleep(1000);
			rightArrow.click();	
			Thread.sleep(1000);
			rightArrow.click();	
			Thread.sleep(1000);
	}
		public void leftArrowClick() throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOfAllElements(leftArrow));	 
			leftArrow.click();
			Thread.sleep(1000);
			leftArrow.click();
			Thread.sleep(1000);
			leftArrow.click();	

	}
	
}
