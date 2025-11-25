package pageobjects.com;

import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

class Testing {
	WebDriver driver = new ChromeDriver();
	String path = System.getProperty("user.dir") + ("//src//test//java//pageobjects//com//credential.properties");
	Properties prop = new Properties();
	@Test
	public void setup() throws IOException {

		
		//FileInputStream fis = new FileInputStream(path);
		//prop.load(fis);

		String username = prop.getProperty("username");
		String passwd = prop.getProperty("passwd");
		String productName = prop.getProperty("productName");
		Login l = new Login(driver);
		AddtoCart atc = new AddtoCart(driver);
		Checkout co = new Checkout(driver);
		l.loginPage(username, passwd);
		atc.addToCartPage(productName);
		co.checkOutPage();
	}

	@BeforeTest
	public void login() throws IOException {
		try{
		FileInputStream fis = new FileInputStream(path);
		prop.load(fis);
		String url = prop.getProperty("url");
		driver.get(url);

		}
		catch(Exception e) {
			System.out.println("Issues in File");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@AfterTest
	public void closing() {
		driver.quit();
	}
}
