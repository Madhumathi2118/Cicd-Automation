package selPractice;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class addtoCartProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/seleniumPractise/");
ArrayList<String> items= new ArrayList<String>();
items.add("Tomato");
items.add("Carrot");
items.add("Cucumber");
List<WebElement> products= driver.findElements(By.xpath("//div[@class='product']"));
List<WebElement> addtoCart= driver.findElements(By.xpath("//button[text()='ADD TO CART']"));
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='product']")));
////button[text()='ADD TO CART']
int count=0;
/*for(WebElement product:products) {
	String prodName=product.getText().split("-")[0].trim();
	System.out.println(prodName);*/
for(int i=0; i<products.size(); i++) {
	//System.out.println(products.size());
	String prodName=products.get(i).getText().split("-")[0].trim();
	//System.out.println(prodName);
if(items.contains(prodName))
	{addtoCart.get(i).click();
count++;}

if(count==items.size()) {break;}
}
	}}
