package selPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class checkBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement check= driver.findElement(By.id("checkBoxOption1"));
		check.click();
		Assert.assertTrue(check.isSelected());
		check.click();
		Assert.assertFalse(check.isSelected());
		List<WebElement> checkboxesTotal= driver.findElements(By.id("checkbox-example"));
		System.out.println(checkboxesTotal.size());
		
	}

}
