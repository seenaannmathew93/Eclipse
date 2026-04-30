package Base;

	import java.io.IOException;

import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Page.KPAddproperty;
import Page.KPHomepage;
	import Page.KPLoginpage;

	public class KPBaseclass {
		
		public static WebDriver driver;
		public KPLoginpage login;
		public KPHomepage home;
		public KPAddproperty property;
		
		public static ExtentSparkReporter reporter;
		public static ExtentTest test;
		public static ExtentReports extent;
		
		@BeforeTest
		public void setUp()
		{
			reporter = new ExtentSparkReporter("./Reports/myreports1.html");
			reporter.config().setDocumentTitle("Automation report");
			reporter.config().setReportName("Functional test");
			reporter.config().setTheme(Theme.DARK);
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("HostName", "LocalHost");
			extent.setSystemInfo("os", "Window10");
			extent.setSystemInfo("TesterName", "Seena");
			extent.setSystemInfo("BrowserName", "Chrome");

			driver = new ChromeDriver();
			driver.get("https://keralaproperty.in/member/login/");
		}
		
		@BeforeMethod
		public void method()
		{
			login = new KPLoginpage(driver);
			home = new KPHomepage(driver);
			property = new KPAddproperty(driver);
		}
		
		@AfterTest
		public void teardown()
		{
			extent.flush();
		}
		
		@AfterMethod
		public void browserclose(ITestResult result) throws IOException
		{
		    if(result.getStatus()== ITestResult.FAILURE)
		    {
		        test.log(Status.FAIL, "Test case failed is " + result.getName());
		        test.log(Status.FAIL, result.getThrowable());
		    }
		    else if(result.getStatus() == ITestResult.SKIP)
		    {
		        test.log(Status.SKIP, "Test case skipped is " + result.getName());
		    }
		    else if(result.getStatus() == ITestResult.SUCCESS)
		    {
		        test.log(Status.PASS, "Test case passed is " + result.getName());
		    }
	}
		
	}



