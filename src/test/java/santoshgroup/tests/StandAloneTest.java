package santoshgroup.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjectmodel.LandingPage;

public class StandAloneTest {
static String productName = "ADIDAS ORIGINAL";
	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/dashboard/dash");
		driver.findElement(By.id("userEmail")).sendKeys("santoshmeesala94@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Msk5280@");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.mb-3")));
		List <WebElement> products =driver.findElements(By.cssSelector("div.mb-3"));
		WebElement prod =products.stream().filter(s->s.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector("div.card-body button:last-of-type")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); // Wait until the element with class .ng-animating is no longer visible on the page.”
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(p->p.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click(); // Xpath is : (//button[contains(@class,'ta-item')])[2] here we need to select 2nd item.
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		// Wait until submit button is present
				WebElement submitButton = wait.until(
				    ExpectedConditions.presenceOfElementLocated(
				        By.cssSelector(".action__submit")
				    )
				);
				// Scroll into view
				//Scrolls the page so that the submit button comes into view.
				// arguments[0] refers to submitButton.
				// true aligns the element at the top of the viewport.
				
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
			    
		//driver.findElement(By.cssSelector(".action__submit")).click();
		String order = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(order.equalsIgnoreCase("Thankyou for the order."));
		
		
		}

}
