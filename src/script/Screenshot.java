package script;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {
	
	public static void sh() throws IOException {
		
		WebDriver driver;
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Gmail")).click();
		
		//File st = ts.getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(st, new File("./screenshots/screenshot_name.png"));
		
		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(screenshotFile, new File("C:\\screen shot\\gg.png"));
		
		
		driver.switchTo().defaultContent();
		
		List<WebElement> count = driver.findElements(By.linkText("Gmail"));
		
		int s=count.size();
		
		System.out.print(s);
		
		
		
		
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		sh();

	}

}
