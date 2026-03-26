package leafground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
	
	public void xp() {
		
		WebDriver driver;
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/");
		driver.manage().window().maximize();
		
		//id
		driver.findElement(By.id("menuform:j_idt40")).click();
		
		//class
		driver.findElement(By.className("ui-menuitem-submenu")).click();
		
		//name
		driver.findElement(By.name("email")).click();
		
		//relative xpath
				driver.findElement(By.xpath("//li[@id=\"menuform:j_idt40\"]")).click();
				
		//relative xpath (*)
				driver.findElement(By.xpath("//*[@id=\"menuform:m_input\"]")).click();
				
		//Absolute xpath	
				driver.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div[1]/div/form/div[1]/div/input")).click();
		
		
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		//tagname
		//driver.findElement(By.tagName("a")).click();
		
		//linktext
		driver.findElement(By.linkText("About")).click();
		
		driver.navigate().back();
		
		//partial Linktext
		driver.findElement(By.partialLinkText("Ima")).click();  
		
		
		//1.visible Text
		driver.findElement(By.xpath("a//[text()='Gmail']")).click();
		
		
		//2.Contains
		driver.findElement(By.xpath("a//[contains(text(),'Gma')]"));
		
		
		//3.Starts
		driver.findElement(By.xpath("a//[starts-with(text(),'G')]"));
		
		
		
		
		
		
		
		
		
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		xpath x = new xpath();
		x.xp();

	}

}
