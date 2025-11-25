package selPractice;

import java.util.List;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;



public class Basetest {
	WebDriver driver = new ChromeDriver();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
ArrayList<String> itemsNeeded = new ArrayList<String>();
//{"Cucumber","Carrot","Cauliflower"};
itemsNeeded.add("Cucumber");
itemsNeeded.add("Carrot");
itemsNeeded.add("Cauliflower");
//Beetroot - 1 Kg

WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='product-action']/button")));
//JavascriptExecutor js = (JavascriptExecutor) driver;
//js.executeScript("window.scrollBy(0,500)");
List<WebElement> products= driver.findElements(By.xpath("//div[@class='product']"));
int count=0;
for(int i=0; i<products.size(); i++) {
	String productName= products.get(i).getText();
	String formattedName= productName.split("-")[0].trim();
	if (itemsNeeded.contains(formattedName)) {
		List<WebElement> addToCart= driver.findElements(By.xpath("//div[@class='product-action']/button"));
		addToCart.get(i).click();
		count++;
		if(count==itemsNeeded.size()){
		break;}
		
	}
//Cauliflower - 1 Kg
}
	}

}
