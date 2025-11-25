package selPractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.Assert;


public class extentReports {
	
public static void main(String[] args) throws IOException {
	WebDriver driver =new ChromeDriver();

	String path = System.getProperty("user.dir")+"/reports/reportsExtent.html";
	ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	ExtentReports extent = new ExtentReports();
	extent.attachReporter(reporter);
	reporter.config().setReportName("Extent Reports");
	reporter.config().setDocumentTitle("Reports Generation");
	extent.setSystemInfo("Name", "Madhu");
	ExtentTest test = extent.createTest("Test Automation Results");
	try {
		driver.get("https://www.google.com/");
		String title=driver.getTitle();
		Assert.assertEquals(title, "Googlejkjsk");
		test.pass("Automation is passed");
	}
	catch(Throwable e) {
		e.printStackTrace();
		TakesScreenshot ts= (TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("screenshot.png");
		FileUtils.copyFile(src, dest);
		test.fail("Test failed: " + e.getMessage()).addScreenCaptureFromPath(dest.getAbsolutePath());
	}
	finally {
		driver.close();
		extent.flush();
	}
}
}
