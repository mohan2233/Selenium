package script;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Icon_name {
	
static WebDriver driver;
	
	public static void ic() {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		WebElement mic = driver.findElement(By.xpath("//*[@jscontroller='unV4T']"));
		
		Actions mouse = new Actions(driver);
		
		mouse.moveToElement(mic).perform();
		
		String iconname = mic.getAttribute("aria-label");
		
		System.out.print(iconname);
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ic();
	}

}
