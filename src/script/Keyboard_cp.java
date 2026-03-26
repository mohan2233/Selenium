package script;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_cp {

	public class Kcp {
		
		static WebDriver driver;
		
		public static void kb() throws AWTException, InterruptedException {
			
			driver = new ChromeDriver();
			driver.get("https://workspace.google.com/");
			driver.manage().window().maximize();
			
			WebElement g = driver.findElement(By.linkText("Gmail"));
			
			Actions builder = new Actions(driver);
			
			builder.keyDown("keys.Control").sendKeys("c").keyUp(Keys.CONTROL).perform();
			
			builder.keyDown("keys.Control").sendKeys("c").keyUp(Keys.CONTROL).perform();
			
			
	
		}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	}}
