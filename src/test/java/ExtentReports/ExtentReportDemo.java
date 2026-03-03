package ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {
	ExtentReports extent;
	@BeforeTest
	public void  config()
	{
		// ExtentReports , ExtentSparkReporter
		String path = System.getProperty("user.dir")+ "//santoshextendreports//index.html";
		ExtentSparkReporter reports = new ExtentSparkReporter(path);
		reports.config().setReportName("Web Automation Results");
		reports.config().setDocumentTitle("Test Results");
		
	    extent = new ExtentReports();
		extent.attachReporter(reports);
		extent.setSystemInfo("Tester", "Santosh Kumar");
		
	}
	@Test
	public void initialDemo() {
		
		ExtentTest test = extent.createTest("initialDemo"); //Creates a new test entry in the report with the name "initialDemo".// Here "test" is an object generated from "createdTest" method. this object is unique to every method.it will give all reports back to ExtentReports.
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		driver.close();
		test.fail("Result do not match");
		extent.flush();
		
	}

}
