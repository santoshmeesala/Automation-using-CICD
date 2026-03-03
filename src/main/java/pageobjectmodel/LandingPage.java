package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageobjectmodel.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver; // this refers to the current object — the LandingPage object.
		PageFactory.initElements(driver,this); // Initializes all @FindBy elements in this page class. Use this browser (driver) to initialize the elements of this page object (this).”
	}
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//PageFactory
	
	@FindBy(id="userEmail") // At run time this line act as "driver.findElement(By.id("userEmail"));"
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(id="login")
	WebElement submit;
	
	// ng-tns-c4-8 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error
	
		@FindBy(css="[class*='flyInOut']")
		WebElement errormessage;
	
	public ProductCatlog loginApplication(String email, String password) throws InterruptedException
	{
		userEmail.sendKeys(email);
		
		userPassword.sendKeys(password);
		submit.click();
		ProductCatlog ProductCatlog = new ProductCatlog(driver);
		return ProductCatlog;
		}
	
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errormessage);
		return errormessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	

}
