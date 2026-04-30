package Test;


import org.testng.Assert;
import org.testng.annotations.Test;

import Base.KPBaseclass;
import Page.KPHomepage;

public class KPHometest extends KPBaseclass {
	
	@Test
	public void test()
	{
		 
		test = extent.createTest("TitleVerification");
		String actualtitle =home.homepageTitleVerify();
		
		Assert.assertEquals(actualtitle, "Kerala Real Estate Website - Post Properties | Kerala Property");
	}
	
	@Test
	public void verifyMyPropertyText()
	{
		test = extent.createTest("TextVerification");

	    String actualText = home.getMyPropertyText();

	    Assert.assertEquals(actualText, "My Properties");
	}

}