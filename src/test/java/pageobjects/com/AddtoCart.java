package pageobjects.com;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class AddtoCart extends Abstractcomponents {
	WebDriver driver;
	@FindBy(css=".col-lg-4")
	List<WebElement> prod; 
@FindBy(id="toast-container")
WebElement addedMsgForCart;
@FindBy(xpath="//button[@class='btn w-10 rounded']")
List<WebElement> addToCart; 	
	public AddtoCart(WebDriver driver ) {
		//super();
		this.driver= driver;
		PageFactory.initElements(driver, this);
	
	}
	
	 public void addToCartPage(String productName ) {
		

			//WebDriverWait wa = new WebDriverWait(driver, Duration.ofSeconds(10));
			//wa.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));


			//System.out.println(prod);
			for (int i = 0; i < prod.size(); i++) {
				String prodName = prod.get(i).getText();
				if (prodName.contains(productName)) {
				//	List<WebElement> addToCart = driver.findElements(By.xpath("//button[@class='btn w-10 rounded']"));
					addToCart.get(i).click();
				}
			}
			///WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
			//w.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));

		//	WebElement addedMsgForCart = driver.findElement(By.id("toast-container"));
			elementsToBeAppearedforCart(driver);
			String successMsg = addedMsgForCart.getText();
			Assert.assertEquals(successMsg, "Product Added To Cart");

	 }
}
