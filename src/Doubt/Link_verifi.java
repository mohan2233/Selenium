package Doubt;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_verifi {
	
static WebDriver driver;
	
	public static void iv() throws MalformedURLException {
		
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/broken");
		driver.manage().window().maximize();
		
		List<WebElement> l = driver.findElements(By.tagName("a"));
		
		int s = l.size();
		
		System.out.println(s);
		
		for (int i=0 ; i<s ; i++) {
			
			WebElement data=l.get(i);
			
			String text = data.getText();
			
			System.out.println(text);
			
			String link=data.getAttribute("href");
			
			VerifyLinks(link);
		}
		
	}
	private static void VerifyLinks(String link) throws MalformedURLException {
		// TODO Auto-generated method stub
		URL U = new URL(link);
		
	}
	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		iv();
	}

}
