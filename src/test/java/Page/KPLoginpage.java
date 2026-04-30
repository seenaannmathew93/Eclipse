package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KPLoginpage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"ulogin\"]")
	WebElement kpusername;
	
	@FindBy(xpath="//*[@id=\"upass\"]")
	WebElement password;
	
	@FindBy(xpath="//*[@id=\"sub_logbtn\"]")
	WebElement loginbutton;
	
	
	public KPLoginpage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String username, String pswd)
	{
		kpusername.clear();
		kpusername.sendKeys(username);
		password.clear();
		password.sendKeys(pswd);
	}
	
	public void loginClick()
	{
		loginbutton.click();
	}
}
	