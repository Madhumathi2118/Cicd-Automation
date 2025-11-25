package selPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Tooltip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
driver.get("https://www.globalsqa.com/demo-site/tooltip/");
WebElement image = driver.findElement(By.cssSelector("img[alt='St. Stephen's Cathedral']"));
Actions a = new Actions(driver);
a.moveToElement(image).build().perform();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
WebElement tooltip=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='tooltip']")));
System.out.println("Tooltip text: " + tooltip.getText());

	}

}
