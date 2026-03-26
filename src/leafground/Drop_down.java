package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Drop_down {
	
	static WebDriver driver;
	
	public static void dd() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt40']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_dropdown']")).click();
		
		driver.findElement(By.xpath("//select[@class='ui-selectonemenu']")).click();

		driver.findElement(By.xpath("(//option[@class='ui-selectonemenu-label'])[2]")).click();
		
		driver.findElement(By.xpath("//label[@id='j_idt87:country_label']")).click();
		
		
		
		//driver.findElement(By.xpath("")).click();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		dd();
	}

}
