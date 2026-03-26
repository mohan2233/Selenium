package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag2 {
	
static WebDriver driver;
	
	public static void dr2() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/dashboard.xhtml");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_drag']")).click();
		
		WebElement source = driver.findElement(By.xpath("//div[@id='form:drag_content']"));
		
		WebElement target = driver.findElement(By.xpath("//div[@id='form:drop_content']"));
		
		Actions builder = new Actions(driver);
		
		builder.dragAndDrop(source, target).perform();
		
		
		
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dr2();
	}

}
