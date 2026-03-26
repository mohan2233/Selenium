package script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse {
	
	static WebDriver driver;
	
	public static void gu() {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	
		WebElement jj =  driver.findElement(By.xpath("(//a[@class='gb_Z'])[1]"));
		
		Actions builder = new Actions(driver);
		//builder.contextClick(jj).perform();
		WebElement elementToHold = driver.findElement(By.id("holdElement"));
		builder.clickAndHold(jj).perform();
		
		
		
		
		
		
		
		
		
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		gu();
	}

}
