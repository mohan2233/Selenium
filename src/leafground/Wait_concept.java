package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wait_concept {
	
	static WebDriver driver;
	
	public static void wc() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/dashboard.xhtml");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt40']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_wait']")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[1]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[2]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[3]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[4]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[6]")).click();

		//driver.findElement(By.xpath("")).click();
		
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		wc();
	}

}
