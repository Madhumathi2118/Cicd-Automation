package selPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class formsubmission {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/angularpractice/");
driver.manage().window().maximize();
driver.findElement(By.name("name")).sendKeys("Madhu");
driver.findElement(By.name("email")).sendKeys("madhu123dadadad@gmail.com");
driver.findElement(By.id("exampleInputPassword1")).sendKeys("password123");
driver.findElement(By.id("exampleCheck1")).click();
Assert.assertTrue(driver.findElement(By.id("exampleCheck1")).isSelected());
System.out.println(driver.findElement(By.id("exampleCheck1")).isSelected());
WebElement sd= driver.findElement(By.id("exampleFormControlSelect1"));
Select dropdown= new Select(sd);
dropdown.selectByVisibleText("Female");
driver.findElement(By.id("inlineRadio2")).click();
driver.findElement(By.name("bday")).sendKeys("01/02/2000");
driver.findElement(By.cssSelector("input[type='submit']")).click();
WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-success alert-dismissible']")));
WebElement successMsg =driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible"));
//(By.xpath("//div[@class='alert alert-success alert-dismissible']"));
System.out.println(successMsg.getText());
Assert.assertEquals(successMsg.getText(), "×\n"+ "Success! The Form has been submitted successfully!.");
	}

}
