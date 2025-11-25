package extentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extentreports {
WebDriver driver = new ChromeDriver();
ExtentReports report;
	@BeforeTest
	public void settingConfig() {

		String path = System.getProperty("user.dir")+("\\reports\\index.html");
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setDocumentTitle("Test Results");
		reporter.config().setReportName("Test Automation");
		 report= new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("Madhu", "Tester");
	}
		@Test
		public void initSetup() {
		ExtentTest test= report.createTest("WebAutomation");
		//test.info("Info Details");
		test.log(Status.PASS, "");
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.getTitle());
		
		}
		@AfterTest
		public void closing() {
		driver.close();
		report.flush();
	}
	
}
