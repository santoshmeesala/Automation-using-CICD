package santoshgroup.testcomponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.LandingPage;

public class BaseTest {
	
	public static WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException 
	{
		//property class
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+ "//src//main//java//pageobjectmodel//resources//GlobalData.properties");
		prop.load(fis);
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser"): prop.getProperty("browser");
		//String browserName = prop.getProperty("browser");
		if (browserName.contains("chrome"))
		//if (browserName.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if (browserName.contains("headless")) {
				options.addArguments("headless"); // It tells the browser to run headless mode.
				options.addArguments("--window-size=1920,1080");
				//driver.manage().window().setSize(new Dimension(1920,1080));
			}
			 driver = new ChromeDriver(options); // Launch chrome using the Configurations present inside the "options" object.In options we have add headless mode it will run in headless mode, otherwise it will run as normal mode. 
			// options.addArguments("--window-size=1920,1080");
			//driver.manage().window().setSize(new Dimension(1920,1080)); // full screen.
		
		
	    }
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			// firefox	
		}

		else if (browserName.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			driver= new EdgeDriver();
			// edge
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver; // So that other classes/tests can use the browser instance created here.
}
	public List<HashMap<String, String>> getJsonDataToHashMap(String filepath) throws IOException
	{
		// read Json to String
		
String jsonContent = FileUtils.readFileToString(new File(filepath),(StandardCharsets.UTF_8));

		// String to HashMAp - Jackson datbind
  ObjectMapper mapper = new ObjectMapper();
  List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {} );
  return data;
  // {map, map}

	}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		 TakesScreenshot ts = (TakesScreenshot)driver; // Treat this driver object as a TakesScreenshot object.”
		 File source =ts.getScreenshotAs(OutputType.FILE);
		 File file = new File(System.getProperty("user.dir")+"//reports//"+ testCaseName +".png"); // System.getProperty() is a built-in Java method that retrieves system properties. It belongs to the System class in Java:
         FileUtils.copyFile(source,file);
		 return System.getProperty("user.dir")+"//reports//"+ testCaseName +".png";
		
	}
	
	@BeforeMethod (alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver(); // We assign the returned WebDriver to the class-level driver variable so that the browser instance created in initializeDriver() is stored and reused across the framework, including page objects, test methods, and teardown operations.
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	
	@AfterMethod (alwaysRun=true)
	public void teardown()
	{
		driver.close();
	}
	
   }
