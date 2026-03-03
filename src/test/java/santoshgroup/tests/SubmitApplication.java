package santoshgroup.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.LandingPage;
import pageobjectmodel.OrderPage;
import pageobjectmodel.ProductCatlog;
import santoshgroup.testcomponents.BaseTest;
import pageobjectmodel.CartPage;
import pageobjectmodel.CheckoutPage;
public class SubmitApplication extends BaseTest {

	String productName = "ADIDAS ORIGINAL";
	
	@Test (dataProvider="getData", groups={"Purchase"})
	//public void submitOrder(String email, String Password, String productName) throws IOException
	public void submitOrder(HashMap<String,String> input) throws IOException // Here we receiving input of HashMAP (map object) and placed in "input"
, InterruptedException
	{
		
	 // LandingPage landingPage = launchApplication();This line no more required because in parentClass have given Annotation method as @BeforeMethod so first that method will execute. // Stores the returned LandingPage object in a variable named landingPage.
	 
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
    ProductCatlog ProductCatlog= landingPage.loginApplication(input.get("email"), input.get("Password") );
    
		//ProductCatlog ProductCatlog= landingPage.loginApplication(email, Password);
		
		
		List <WebElement> products= ProductCatlog.productList();
		ProductCatlog.addProductToCart(input.get("product")); // previously in place of "product" "productName" we place.
		CartPage CartPage = ProductCatlog.goToCartPage();
		
		Boolean match =CartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage lastpage  = CartPage.goToCheckout();
		lastpage.selectCountry("india");
	
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));

		// Wait until submit button is present
		WebElement submitButton = wait.until(
		    ExpectedConditions.presenceOfElementLocated(
		        By.cssSelector(".action__submit")
		    )
		);

		// Scroll into view
		((JavascriptExecutor) driver)
		    .executeScript("arguments[0].scrollIntoView(true);", submitButton);

		// Small stabilization wait
		wait.until(ExpectedConditions.elementToBeClickable(submitButton));

		// CLICK using JS (reliable for Angular transition)
		((JavascriptExecutor) driver)
		    .executeScript("arguments[0].click();", submitButton);

		//wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".action__submit"))).click();
		//Thread.sleep(2000);
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		// Below 3 steps are actul code however not work. So we write above javascript code.	    
		//driver.findElement(By.cssSelector(".action__submit")).click();
		
		String order = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(order.equalsIgnoreCase("Thankyou for the order."));
		}
	
	
	// To Verify ADIDAS ORIGINAL is displaying in order page.
	// This is Depentent method.
	
	@Test (dependsOnMethods={"submitOrder"})
	public void orderHistoryTest() throws InterruptedException
	{
		ProductCatlog ProductCatlog= landingPage.loginApplication("santoshmeesala94@gmail.com", "Msk5280@");
		OrderPage orderPage= ProductCatlog.goToOrderPage();
		Assert.assertTrue(orderPage.verifyOrderProduct(productName));
	}


@DataProvider
public Object[][] getData() throws IOException
{ 
	List<HashMap<String,String>> data = getJsonDataToHashMap(System.getProperty("user.dir")+"\\src\\test\\java\\santoshgroup\\data\\PurchaseOrder.json");
	return new Object[][] {{data.get(0)},{data.get(1)}};
	
}

// Below code is HashMap code.
//@DataProvider
//public Object[][] getData()
//HashMap<String,String> map= new HashMap<String,String>();
	//map.put("email", "santoshmeesala94@gmail.com"); // here email and santoshmeesala94@gmail.com key value pairs.
	//map.put("Password", "Msk5280@");
	//map.put("product", "ADIDAS ORIGINAL");
	//HashMap<String,String> map1 = new HashMap<String,String>();
	//map1.put("email", "santoshmeesala94@gmail.com");
	//map1.put("Password", "Msk5280@");
	//map1.put("product", "ZARA COAT 3");
	//return new Object [][] {{map},{map1}}; // You are defining the type of array being created, not a variable.
	
//Using below method also we can pass data. HashMap is suggestable.
//@DataProvider
//public Object[][] getData()
//{
//return new Object[][]{{"santoshmeesala94@gmail.com","Msk5280@","ADIDAS ORIGINAL"},{"santoshmeesala94@gmail.com","Msk5280@","ZARA COAT 3"}}; // Here "object" generic type datatype which can be integer, String. // We can give data like this only. // This line is use when we would like to send data like this.

}

