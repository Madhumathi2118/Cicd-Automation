package selPractice;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinksClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://demoqa.com/links");
driver.manage().window().maximize();
List<WebElement> links = driver.findElements(By.tagName("a"));

for(WebElement link: links) {
	String url = link.getAttribute("href");
	if(url==null||url.isEmpty()) {
		System.out.println("No links");
		continue;
	}
	try {
		URL linkurl = new URL(url);
	HttpURLConnection conn = (HttpURLConnection)linkurl.openConnection();
	conn.setRequestMethod("HEAD");
	conn.connect();
	int resCode = conn.getResponseCode();
	if(resCode>=400) {
		System.out.println("The link " +url+" are broken");
	}
	else {
		System.out.println("The link "+url+" are not broken");

	}
	}
	catch(Exception e) {
		System.out.println("No connection");
	}
}


	}

}
