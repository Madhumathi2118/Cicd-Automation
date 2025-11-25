package pageobjects.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	WebDriver driver;

	public Login(WebDriver driver) {
		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "userEmail")
	WebElement uname;

	@FindBy(id = "userPassword")
	WebElement pwd;

	@FindBy(id = "login")
	WebElement submit;

	public void loginPage(String un, String passwd) {

		uname.sendKeys(un);
		pwd.sendKeys(passwd);
		submit.click();
		String pageSource=driver.getPageSource();
		System.out.println(pageSource);

	}

}
