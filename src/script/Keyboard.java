package script;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard {
	
	static WebDriver driver;
	
	public static void kb() throws AWTException, InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://workspace.google.com/");
		driver.manage().window().maximize();
		
		WebElement g = driver.findElement(By.linkText("Gmail"));
		
		Actions builder = new Actions(driver);
		builder.contextClick(g).perform();
		
		Thread.sleep(1000);
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_UP);
		r.keyPress(KeyEvent.VK_PAGE_DOWN);
		r.keyPress(KeyEvent.VK_PAGE_UP);
		
		
	}
	public static void main(String[] args) throws AWTException, InterruptedException {
		// TODO Auto-generated method stub
		kb();
	}

}
