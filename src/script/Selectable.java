package script;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Selectable {
	
static WebDriver driver;
	
	public static void gu() {
		
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/selectable/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		List<WebElement> se = driver.findElements(By.xpath("//ol[@id='selectable']/li"));
		
		Actions builder = new Actions(driver);
		
		//builder.contextClick().perform();
		
		//builder.clickAndHold(se.get(1)).clickAndHold(se.get(5)).perform();
		
		builder.keyDown(Keys.CONTROL).click(se.get(0)).click(se.get(2)).click(se.get(5)).perform();
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		gu();
	}

}
