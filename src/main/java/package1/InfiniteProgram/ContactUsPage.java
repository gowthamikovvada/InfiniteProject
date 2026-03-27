package package1.InfiniteProgram;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	public  ContactUsPage(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="#input_1_1")
	private WebElement fullName;
	
	@FindBy(css="#input_1_2")
	private WebElement title;
	
	@FindBy(css="input[type='email']")
	private WebElement emailId;
	
	@FindBy(css="#input_1_4")
	private WebElement organization;
	

	
	
	
	public void fullNameFetch() throws InterruptedException, EncryptedDocumentException, IOException {
		wait.until(ExpectedConditions.visibilityOfAllElements(fullName));
		FileInputStream f1=new FileInputStream("C:\\Users\\prabh\\eclipse-workspace\\InfiniteProgram\\ExcelsheetFolder\\ContactUsFields.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		Sheet s1=wb.getSheet("contact");
		Row r1=s1.getRow(1);
	Cell c1=	r1.getCell(0);
	fullName.sendKeys(c1.getStringCellValue());
		
	}
	public void titleFetch() throws InterruptedException, EncryptedDocumentException, IOException {
		wait.until(ExpectedConditions.visibilityOfAllElements(title));
		FileInputStream f1=new FileInputStream("C:\\Users\\prabh\\eclipse-workspace\\InfiniteProgram\\ExcelsheetFolder\\ContactUsFields.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		
	title.sendKeys(wb.getSheet("contact").getRow(1).getCell(1).getStringCellValue());
		
	}
	public void emailFetch() throws InterruptedException, EncryptedDocumentException, IOException {
		wait.until(ExpectedConditions.visibilityOfAllElements(emailId));
		FileInputStream f1=new FileInputStream("C:\\Users\\prabh\\eclipse-workspace\\InfiniteProgram\\ExcelsheetFolder\\ContactUsFields.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		
		emailId.sendKeys(wb.getSheet("contact").getRow(1).getCell(2).getStringCellValue());
		
	}
	public void organizationFetch() throws InterruptedException, EncryptedDocumentException, IOException {
		wait.until(ExpectedConditions.visibilityOfAllElements(organization));
		FileInputStream f1=new FileInputStream("C:\\Users\\prabh\\eclipse-workspace\\InfiniteProgram\\ExcelsheetFolder\\ContactUsFields.xlsx");
		Workbook wb=WorkbookFactory.create(f1);
		
		organization.sendKeys(wb.getSheet("contact").getRow(1).getCell(3).getStringCellValue());
		
	}
	
	
	
}
