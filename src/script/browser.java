package script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class browser {
	
	static WebDriver driver;
	
	public static void chro() {
		
		driver = new ChromeDriver();
		driver.get("https://test.exorado.in/accounts/sign-in");
		driver.manage().window().maximize();
		driver.get("https://Exo_ver_1:Exo_ver_1@test.exorado.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@class='w-full mt-1 p-2 border rounded-md outline-none border-gray-300']")).sendKeys("myxyxqkuocvkydlzmz@nespj.com");
		driver.findElement(By.xpath("//input[@class='mt-1 w-full px-4 py-2 border rounded-md border-gray-300']")).sendKeys("Exo_ver_1");
		
		//driver.findElement(By.xpath("//*[@class='recaptcha-checkbox-border']")).click();
		driver.findElement(By.xpath("//button[@class='w-1/3 px-4 py-2 rounded-full text-white bg-btn-primary flex justify-center items-center ']")).click();

		//driver.get("https://Exo_ver_1:yourPassword@test.exorado.in");
	}
	
	public static void edge() {
		
		driver = new EdgeDriver();
		driver.get("https://test.exorado.in/accounts/sign-in");
		driver.manage().window().maximize();
		driver.get("https://Exo_ver_1:Exo_ver_1@test.exorado.in");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//input[@class='w-full mt-1 p-2 border rounded-md outline-none border-gray-300']")).sendKeys("myxyxqkuocvkydlzmz@nespj.com");
		driver.findElement(By.xpath("//input[@class='mt-1 w-full px-4 py-2 border rounded-md border-gray-300']")).sendKeys("Exo_ver_1");
		driver.findElement(By.xpath("//*[@class='recaptcha-checkbox-border']")).click();
		driver.findElement(By.xpath("//button[@class='w-1/3 px-4 py-2 rounded-full text-white bg-btn-primary flex justify-center items-center ']")).click();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		chro();
		edge();
		

	}

}
