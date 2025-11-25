package selPractice;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		String parent = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for(String child : windows){
			if(!child.equals(parent)) {
	        driver.switchTo().window(child);
	      
			System.out.println(driver.getTitle());
		}}
		}

}
