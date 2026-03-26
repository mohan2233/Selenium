package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_URL_page_source {
	
	static WebDriver driver;
	
	public static void gu() {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.leafground.com/dashboard.xhtml");
		
		driver.navigate().back();
		
		driver.navigate().forward();

		driver.navigate().refresh();
		
		String title = driver.getTitle();
		
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		
		System.out.println(url);
		
		String pagesource = driver.getPageSource();
		
		System.out.println(pagesource);

		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		gu();
	}

}
