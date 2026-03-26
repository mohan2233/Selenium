package script;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Two_Tabs {
	
	static WebDriver driver;
	
	public static void btt() {
		
		driver = new ChromeDriver();
		driver.get("https://workspace.google.com/intl/en-US/gmail/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js1 = (JavascriptExecutor)driver;
		js1.executeScript("window.open('https://www.google.com/imghp?hl=en&tab=ri&ogbl')");
			
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));
		
			driver.switchTo().window(tabs.get(0));
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		btt();
	}

}
