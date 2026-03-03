package pageobjectmodel.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageobjectmodel.CartPage;
import pageobjectmodel.OrderPage;

public class AbstractComponents {
	WebDriver driver;
	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="button[routerlink*='cart']") // driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
	WebElement cartHead;
	
	@FindBy(css="button[routerlink*='myorders']") 
	WebElement orderPage;

	public void waitForElementToAppear(By findBy)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy)); // wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.mb-3")));
	}
public void waitForWebElementToAppear(WebElement santosh)
{
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(santosh));
}
	public void waitForElementToDisappear(WebElement ele)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	
	public  CartPage goToCartPage()
	{
		cartHead.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
		}
	
	public OrderPage goToOrderPage()
	{
		orderPage.click();
		OrderPage orderPage= new OrderPage(driver);
		return orderPage;
	}
	
}
