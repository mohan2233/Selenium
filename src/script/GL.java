package script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GL {
	
	static WebDriver driver;
	
	public static void lg() {
	
	driver = new ChromeDriver();
	driver.get("https://www.leafground.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//li[@id='menuform:j_idt38']")).click();
	
	driver.findElement(By.xpath("//li[@id='menuform:m_dashboard']")).click();
	
	driver.navigate().refresh();
	
	driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
	
	driver.navigate().refresh();
	
	driver.findElement(By.xpath("//li[@id='menuform:j_idt40']")).click();
	
	
	
	//li[@id='menuform:j_idt40']
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		lg();
	}

}
