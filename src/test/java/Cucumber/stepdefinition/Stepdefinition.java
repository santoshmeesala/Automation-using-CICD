package Cucumber.stepdefinition;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageobjectmodel.CartPage;
import pageobjectmodel.CheckoutPage;
import pageobjectmodel.LandingPage;
import pageobjectmodel.ProductCatlog;
import santoshgroup.testcomponents.BaseTest;

public class Stepdefinition extends BaseTest {
	
	public  ProductCatlog ProductCatlog;
	public LandingPage landingpage;
	
	
	@Given("I landed on Ecommerce page")
	
	public void I_landed_on_Ecommerce_page() throws IOException {
		landingPage = launchApplication();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	
	public void logged_in_with_username_and_password(String username, String password) throws InterruptedException // Parameters are the variables defined in the method declaration.
	{
		ProductCatlog= landingPage.loginApplication(username,password) ; // Arguments are the actual values passed when calling a method.
	} 
	
	@Given ("^I add product to (.+) cart$")
	public void i_add_product_to_cart(String product)
	{
		List <WebElement> products= ProductCatlog.productList();
		ProductCatlog.addProductToCart(product); 
	}
	
	@And ("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String product)
	{
CartPage CartPage = ProductCatlog.goToCartPage();
		
		Boolean match =CartPage.verifyProductDisplay(product);
		Assert.assertTrue(match);
		CheckoutPage lastpage  = CartPage.goToCheckout();
		lastpage.selectCountry("india");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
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
	}
	
	@Then("{string} message is displayed on confirmation page")
	public void message_is_displayed_on_confirmation_page(String string)
	{
		String order = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(order.equalsIgnoreCase(string));
	}
	
	@Then ("{string} message is displayed")
	public void message_is_displayed(String string)
	{
		Assert.assertEquals(landingPage.getErrorMessage(), string);
	}

}
