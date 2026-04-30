package Test;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.KPBaseclass;
import Page.KPLoginpage;

public class KPLogintest extends KPBaseclass {
	
	
	
	@Test
	public void logintest()
	{
		test = extent.createTest("Validlogintest");
		
		login.setValues("amina@gmail.com", "ab");
		login.loginClick();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.urlContains("myhome"));
		
		String expectedurl = "https://keralaproperty.in/member/myhome/";
		String actualurl = driver.getCurrentUrl();
		
		Assert.assertEquals(actualurl, expectedurl);
	}

}
