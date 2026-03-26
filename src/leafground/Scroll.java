package leafground;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll {
	
static WebDriver driver;
	
	public static void sr() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("window.scrollBy(0,1000)", "");
		
		Thread.sleep(1000);
		
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		
		js1.executeScript("window.scrollBy(0,-1000)", "");
		
		
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		sr();
	}

}
