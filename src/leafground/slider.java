package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class slider {
	
	static WebDriver driver;
	
	public static void sl() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_drag']")).click();
		
		//forward move
		
		WebElement from=driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]"));
		
		Actions builder = new Actions(driver);
		
		builder.dragAndDropBy(from, 100, 0).perform();
		
		//backward move
		
		WebElement from1=driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[2]"));
		
		Actions builder1 = new Actions(driver);
		
		builder1.dragAndDropBy(from1, -100, 0).perform();
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sl();
	}

}
