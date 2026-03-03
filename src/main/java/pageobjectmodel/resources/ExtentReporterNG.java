package pageobjectmodel.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public static ExtentReports getReportObject()
	{
		// ExtentReports , ExtentSparkReporter
				String path = System.getProperty("user.dir")+ "//santoshextendreports//index.html";
				
				ExtentSparkReporter reports = new ExtentSparkReporter(path); // This line creates a Spark Reporter object and tells it: “Generate the HTML report at this location.”
   
                // reports (Object) only defines where and how the report should be generated.
				
				reports.config().setReportName("Web Automation Results");
				reports.config().setDocumentTitle("Test Results");
				
				ExtentReports extent = new ExtentReports();
				extent.attachReporter(reports);
				extent.setSystemInfo("Tester", "Santosh Kumar");
				return extent;
	}

}
