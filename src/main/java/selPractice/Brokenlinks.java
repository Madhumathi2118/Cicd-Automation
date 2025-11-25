package selPractice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinks {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://www.eddymens.com/blog/page-with-broken-pages-for-testing-53049e870421");
//driver.get("http://www.zlti.com");
driver.manage().window().maximize();
List<WebElement> links= driver.findElements(By.tagName("a"));

for(WebElement link:links) {
	//WebElement link= driver.findElement(By.cssSelector("href"));
	String url = link.getAttribute("href");
if (url==null || url.isEmpty()) {
	continue;
}
try {
HttpURLConnection conn = (HttpURLConnection)(new URL(url).openConnection());

//HttpURLConnection conn = (HttpURLConnection)(new URI(url).toURL().openConnection());
conn.setRequestMethod("HEAD");
conn.connect();
int responseCode=conn.getResponseCode();
if (responseCode >=400) {
	System.out.println("The link " +url+ " is broken");
}
else {
	System.out.println("The link " +url+ " is valid");

}}
catch(Exception e) {
	System.out.println("Error checking link: " + url + " — " + e.getMessage());
}
	}
	}
}
