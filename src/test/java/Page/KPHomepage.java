package Page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KPHomepage {
	
	WebDriver driver;
	
	@FindBy(xpath="//h2[normalize-space()='My Properties']")
	WebElement myproperty;
	
	
	
	public KPHomepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public String homepageTitleVerify()
	{
		return driver.getTitle();
	}
	
	public String getMyPropertyText() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(myproperty));
	    return myproperty.getText();
	}

}
