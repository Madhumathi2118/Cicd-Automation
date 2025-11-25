package pageobjects.com;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Abstractcomponents {
	WebDriver driver;
	public void elementsToBeAppeared(WebDriver driver) {
	WebDriverWait wa = new WebDriverWait(driver, Duration.ofSeconds(10));
	wa.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));
	//WebDriverWait waiting = new WebDriverWait(driver, Duration.ofSeconds(10));
	//waiting.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item.list-group-item.ng-star-inserted")));
	}
	public void elementsToBeAppearedforCart(WebDriver driver) {
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(10));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));


	}
}
