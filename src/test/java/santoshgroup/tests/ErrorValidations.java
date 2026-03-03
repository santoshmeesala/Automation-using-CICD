package santoshgroup.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjectmodel.CartPage;
import pageobjectmodel.ProductCatlog;
import santoshgroup.testcomponents.BaseTest;
import santoshgroup.testcomponents.Retry;
public class ErrorValidations extends BaseTest {

	@Test (groups={"ErrorHandling"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException
	{
		
	 
	 
	 // LandingPage landingPage = launchApplication();This line no more required because in parentClass have given Annotation method as @BeforeMethod so first that method will execute. // Stores the returned LandingPage object in a variable named landingPage.
	 
		
	 landingPage.loginApplication("santoshmeesala@gmail.com", "Msk5280@");
	 
	 Assert.assertEquals(landingPage.getErrorMessage(),"Incorrect email or password." );
	 
	 System.out.println("Starting loginErrorValidation test...");
		}
	
	@Test 
	public void productErrorvalidation() throws IOException, InterruptedException
	{
		
	 String productName = "ADIDAS ORIGINAL";
	 
	 // LandingPage landingPage = launchApplication();This line no more required because in parentClass have given Annotation method as @BeforeMethod so first that method will execute. // Stores the returned LandingPage object in a variable named landingPage.
	 
		
		ProductCatlog ProductCatlog= landingPage.loginApplication("santoshmeesala94@gmail.com", "Msk5280@");
		
		
		List <WebElement> products= ProductCatlog.productList();
		ProductCatlog.addProductToCart(productName);
		CartPage CartPage = ProductCatlog.goToCartPage();
		
		Boolean match = CartPage.verifyProductDisplay("US POLO ASSN");
		Assert.assertFalse(match);
	}
}


