package pageobjectmodel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pageobjectmodel.AbstractComponents.AbstractComponents;

public class ProductCatlog extends AbstractComponents {
	WebDriver driver;
	public ProductCatlog(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	// List <WebElement> products =driver.findElements(By.cssSelector("div.mb-3"));
	//PageFactory
	
	@FindBy(css="div.mb-3") // At run time this line act as "driver.findElement(By.cssSelector("div.mb-3"));"
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	By productsBy =By.cssSelector("div.mb-3");
	By addToCart =By.cssSelector("div.card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	
	public List<WebElement> productList()
	{
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
	
		WebElement prod =products.stream().filter(s->s.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) // Here productName is parameter.
	{
		WebElement prod = getProductByName(productName);
		
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
		
	}

	
	
}

