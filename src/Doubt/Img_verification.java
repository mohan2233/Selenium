package Doubt;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Img_verification {
	
	static WebDriver driver;
	
	public static void iv() {
		
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/broken");
		driver.manage().window().maximize();
		
		List<WebElement> ak = driver.findElements(By.tagName("img"));
		
		int image_size = ak.size();
		
		System.out.println(image_size);
		
		for(int i=0 ; i<image_size ; i++) {
			
			WebElement single = ak.get(i);
			
			String text = single.getText();
			
			String value = single.getAttribute("naturalWidth");
			
			System.out.println(value);
			
			verifylinks(value);
			
		}		
		
		
	}

	private static void verifylinks(String value) {
		// TODO Auto-generated method stub
		
		if(value.equals("0")) {
			System.out.println("broken");
		}
		else {
			System.out.println("Not broken");
		}
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		iv();
	}

}
