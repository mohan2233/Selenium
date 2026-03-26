package leafground;
import org.openqa.selenium.By;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
	
	public static void al() throws InterruptedException {
		
		WebDriver driver;
		
		driver = new ChromeDriver();
		driver.get("https://www.leafground.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//li[@id='menuform:j_idt39']")).click();
		
		driver.findElement(By.xpath("//li[@id='menuform:m_overlay']")).click();

		driver.findElement(By.xpath("//*[@id='j_idt88:j_idt91']")).click();
		
		driver.switchTo().alert().accept();
		
		driver.findElement(By.xpath("//button[@id='j_idt88:j_idt93']")).click(); 
		
		driver.switchTo().alert().accept();
		
		driver.findElement(By.xpath("//button[@id='j_idt88:j_idt95']")).click(); 
		
		driver.findElement(By.xpath("//button[@id='j_idt88:j_idt98']")).click();
		
		driver.findElement(By.xpath("//button[@id='j_idt88:j_idt100']")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//span[@class='ui-icon ui-icon-closethick'])[2]")).click();
		
		driver.findElement(By.xpath("//*[@id=\'j_idt88:j_idt104\']")).click();
		
		driver.switchTo().alert().sendKeys("Mohan");
		
		driver.switchTo().alert().accept();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[7]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[10]")).click();
		
		driver.findElement(By.xpath("(//span[@class='ui-button-text ui-c'])[8]")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-extlink']")).click();
		
		driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-newwin']")).click();

		driver.findElement(By.xpath("(//span[@class='ui-icon ui-icon-closethick'])[3]")).click();
		
		//driver.findElement(By.xpath("")).click();
		
		

		
		System.out.println(((HasCapabilities) driver).getCapabilities().getBrowserVersion());
		
		
	}
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		al();

	}

}
