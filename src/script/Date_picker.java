package script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_picker {
		
		static WebDriver driver;
		
		public static void tx() {
			
			driver = new ChromeDriver();
			driver.get("https://jqueryui.com/datepicker/");
			driver.manage().window().maximize();
			
			driver.switchTo().frame(0);
		
			driver.findElement(By.xpath("//input[@id='datepicker']")).click();
			
			String dat = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();

			while (!(dat.equals("March 2026"))) {
				
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
				
			dat=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
				
			}
			
			WebElement jk = driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr[2]/td[4]"));
			
			jk.click();

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		tx();
	}

}
