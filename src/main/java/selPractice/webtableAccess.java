package selPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtableAccess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://cosmocode.io/automation-practice-webtable/");
WebElement AlgDinCurr=driver.findElement(By.xpath("//table //tr[4] //td[4]"));
System.out.println("The currency of Algeria is "+AlgDinCurr.getText());
	}

}
