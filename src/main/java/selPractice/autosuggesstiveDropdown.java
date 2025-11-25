package selPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class autosuggesstiveDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
// auto suugestive dropdown
driver.findElement(By.id("autosuggest")).sendKeys("ind");
WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li[class='ui-menu-item'] a")));

List<WebElement> options =driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
System.out.println(driver.findElement(By.id("autosuggest")).getText());

for(WebElement option:options) {
	
	String optionName= option.getText();
	if(optionName.equalsIgnoreCase("India")) {
		option.click();
		break;
	}
		
	}
System.out.println(driver.findElement(By.id("autosuggest")).getText());
}

	}


