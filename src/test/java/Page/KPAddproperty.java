package Page;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPAddproperty {
	
	WebDriver driver;
	
	@FindBy(xpath="//a[normalize-space()='Add Property']")
	WebElement addProperty;
	
	@FindBy(xpath="//*[@id=\"frm_property\"]/div[2]/div[1]/div")
	WebElement propertyfor;
	
	@FindBy(xpath="//*[@id=\"listtype\"]")
	WebElement listingPlan;
	
	@FindBy(xpath="//*[@id=\"proplabel\"]")
	WebElement propertyLabel;
	
	@FindBy(xpath="//select[@id='propcategory']")
	WebElement propertycategory ;
	
	
	@FindBy(xpath="//*[@id=\"district\"]")
	WebElement district;
	
	@FindBy(xpath="//*[@id=\"proplocation\"]")
	WebElement propertylocation;
	
	@FindBy(xpath="//*[@id=\"propaddress\"]")
	WebElement address;
	
	@FindBy(xpath="//*[@id=\"introlabel\"]")
	WebElement propertyTitle;
	
	@FindBy(xpath="//iframe")
	WebElement iframeSummary;
	
	@FindBy(xpath="//body[contains(@class,'wysihtml5-editor')]")
	WebElement summary;
	
	@FindBy(xpath="//*[@id=\"userfile\"]")
	WebElement fileUpload;
	
	@FindBy(xpath="//*[@id=\"sub_frmproperty\"]")
	WebElement submitButton;
	
	
	public KPAddproperty(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addpropertyClick()
	{
		addProperty.click();
	}
	
	public void setValues(String propertylabel, String propertyaddress)
	{
		propertyLabel.sendKeys(propertylabel);
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(propertycategory));
		

		
		Select category = new Select(propertycategory);
		category.selectByVisibleText("Commercial Buildings");
		
		Select dist = new Select(district);
		dist.selectByVisibleText("Ernakulam");
		
		wait.until(ExpectedConditions.elementToBeClickable(propertylocation));
		
		
		Select location = new Select(propertylocation);
		location.selectByVisibleText("Kalamassery");
		
		address.sendKeys(propertyaddress);
		
		
	}
	
	public void propertysummary(String title, String proptysummary) 
	{
		propertyTitle.sendKeys(title);
		
		driver.switchTo().frame(iframeSummary);
		
		summary.sendKeys(proptysummary);
		driver.switchTo().defaultContent();
		
	
	}
	public void fileUpload(String filePath)
	{
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(10));
		wt.until(ExpectedConditions.elementToBeClickable(fileUpload));
		
		fileUpload.sendKeys(filePath);
		
		
	   
	}
	
	
	
	public void buttonClick()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(submitButton));

		submitButton.click();
	}
	

}
