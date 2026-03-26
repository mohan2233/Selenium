package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag {
	
	static WebDriver driver;
	
	public static void dr() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/dashboard.xhtml");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_drag']")).click();
		
		//driver.findElement(By.xpath("//div[@id='form:conpnl_content']")).click();
		
		WebElement from=driver.findElement(By.xpath("//div[@id='form:conpnl_content']"));
		
		Actions builder = new Actions(driver);
		
		//Type - 1
		
		builder.dragAndDropBy(from, 100, 0).perform();
		
		//Type - 2
		
		/*Point d=from.getLocation();
		
		int x=d.getX();
		
		builder.dragAndDropBy(from, x+100, 0).perform();*/
		
		
		
		
		
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dr();
	}

}
