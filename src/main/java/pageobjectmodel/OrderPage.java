package pageobjectmodel;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pageobjectmodel.AbstractComponents.AbstractComponents;

public class OrderPage extends AbstractComponents {
	WebDriver driver;
	public OrderPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (css="tr td:nth-child(3)") // tr td:nth-child(3) means,The 3rd <td> cell in each table row
	List<WebElement> productNames;   
	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	public Boolean verifyOrderProduct(String productName)
	{
		Boolean match = productNames.stream().anyMatch(p->p.getText().equalsIgnoreCase(productName));
		return match;
	}

	
	

}




