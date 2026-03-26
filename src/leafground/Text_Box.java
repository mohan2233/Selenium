package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Text_Box {
	
	static WebDriver driver;
	
	public static void tx() {
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt40']")).click();
		driver.findElement(By.xpath("//li[@id='menuform:m_input']")).click();
		
		driver.findElement(By.xpath("//input[@id='j_idt88:name']")).sendKeys("Mohan");
		
		driver.findElement(By.xpath("//input[@id='j_idt88:j_idt91']")).sendKeys(" , salem");
		
		WebElement ff=driver.findElement(By.xpath("//input[@id='j_idt88:j_idt93']"));
		
		boolean enabled = ff.isEnabled();
		
		System.out.println(enabled);
		
		driver.findElement(By.xpath("//input[@id='j_idt88:j_idt95']")).clear();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;		
		
		js.executeScript("window.scroll(0,300)", "");
		
		System.out.println(driver.findElement(By.xpath("//input[@id='j_idt88:j_idt97']")).getAttribute("value"));
		
		WebElement email = driver.findElement(By.xpath("//input[@id='j_idt88:j_idt99']"));
		
		email.sendKeys("mohan2000@gmail.com");
		
		email.sendKeys(Keys.TAB);
		
		// normal date picking
		
		driver.findElement(By.xpath("//span[@class='ui-button-icon-left ui-icon ui-icon-calendar']")).click();
			
		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr[4]/td[3]")).click();
		
			
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		tx();

	}

}
