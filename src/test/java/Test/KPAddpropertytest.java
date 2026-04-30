package Test;

import java.awt.AWTException;

import org.testng.annotations.Test;

import Base.KPBaseclass;

public class KPAddpropertytest extends KPBaseclass{
	
	@Test
	public void addproperty() throws AWTException
	{
		test = extent.createTest("AddPropertyTest");
		
		property.addpropertyClick();
		property.setValues("ABC Builders", "Sundaragiri");
		
		property.propertysummary("Flat for sale", "ABC builders flat for sale at kalamassery");
		
		
		property.fileUpload("C:\\Users\\ALEX VARGHESE\\Pictures\\ABCbuilders.png");
		
		property.buttonClick();
		
		
	}
	
	

}
