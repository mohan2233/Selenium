package script;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frame{
	
	static WebDriver driver;
	
	public static void dr() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/dashboard.xhtml");
		driver.manage().window().maximize();
		
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
				
		driver.findElement(By.xpath("//li[@id='menuform:m_frame']")).click();
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("(//button[@id='Click'])[1]")).click();
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(0);
		
		List<WebElement> count = driver.findElements(By.tagName("iframe"));
		
		int co = count.size();
		
		System.out.println(co);
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(2);
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.xpath("(//button[@id='Click'])[1]")).click();
		
		driver.switchTo().defaultContent();
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		dr();

	}

}
