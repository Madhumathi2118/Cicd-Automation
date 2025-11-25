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

public class Checkout extends Abstractcomponents{
WebDriver driver;
@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
WebElement myCart;

@FindBy(xpath="//h3[text() ='ZARA COAT 3']")
WebElement prodnameCheck;

@FindBy(xpath="//button[text() ='Checkout']")
WebElement checkOut;


@FindBy(css="input[placeholder='Select Country']")
WebElement selectCountry;

@FindBy(css=".ta-item.list-group-item.ng-star-inserted")
List<WebElement> countrySelect;

@FindBy(css=".action__submit")
WebElement placeOrder;

public Checkout(WebDriver driver) {
	super();
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void checkOutPage() {
	//WebElement myCart = driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']"));
	myCart.click();

	//WebElement prodnameCheck = driver.findElement(By.xpath("//h3[text() ='ZARA COAT 3']"));
	
	Assert.assertEquals(prodnameCheck.getText(), "ZARA COAT 3");
	
	//WebElement checkOut = driver.findElement(By.xpath("//button[text() ='Checkout']"));
	checkOut.click();
	
	//WebElement selectCountry= driver.findElement(By.cssSelector("input[placeholder='Select Country']"));
	selectCountry.sendKeys("Ind");
	//WebDriverWait waiting = new WebDriverWait(driver, Duration.ofSeconds(10));
	//waiting.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item.list-group-item.ng-star-inserted")));

//List<WebElement> countrySelect=	driver.findElements(By.cssSelector(".ta-item.list-group-item.ng-star-inserted"));
for (int i =0 ; i<countrySelect.size(); i++) {
System.out.println(countrySelect.get(i).getText());
if(countrySelect.get(i).getText().equalsIgnoreCase("India")) {
	countrySelect.get(i).click();
	break;
}
else {
	System.out.println("Entered the valid country but not able to choose India");
}

}
/*for(WebElement countryChose:countrySelect) {
	//waiting.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item.list-group-item.ng-star-inserted")));
	//String countryName=countryChose.getText();
	if(countryChose.getText().equalsIgnoreCase("India")) {
		countryChose.click();
	}
	else {
		System.out.println("Entered the valid country but not able to choose India");
	}
}
 */
//waiting.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".action__submit")));

//	WebElement placeOrder = driver.findElement(By.cssSelector(".action__submit"));
	placeOrder.click();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
	WebElement placedMsg = driver.findElement(By.id("toast-container"));
	String placedMessage = placedMsg.getText();
	Assert.assertEquals(placedMessage, "Order Placed Successfully");


}
}
