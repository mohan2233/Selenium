package script;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	import java.time.Duration;
	import java.util.List;

	public class NaukriRecentJobs {

	    public static void main(String[] args) throws InterruptedException {

	        // Setup driver
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // Open Naukri
	        driver.get("https://www.naukri.com");

	        // Search job
	        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Enter skills / designations / companies']"));
	        searchBox.sendKeys("Software Engineer");

	        WebElement locationBox = driver.findElement(By.xpath("//input[@placeholder='Enter location']"));
	        locationBox.sendKeys("Chennai");

	        WebElement searchBtn = driver.findElement(By.xpath("//button[text()='Search']"));
	        searchBtn.click();

	        Thread.sleep(5000); // wait for results

	        // Get job cards
	        List<WebElement> jobs = driver.findElements(By.className("srp-jobtuple-wrapper"));

	        for (WebElement job : jobs) {
	            try {
	                String title = job.findElement(By.className("title")).getText();
	                String company = job.findElement(By.className("comp-name")).getText();
	                String experience = job.findElement(By.className("expwdth")).getText();

	                // 🔥 Key field: posted time
	                String posted = job.findElement(By.className("job-post-day")).getText();

	                // Filter "few hours ago"
	                if (posted.toLowerCase().contains("hour") || 
	                    posted.toLowerCase().contains("just")) {

	                    System.out.println("🔥 Recent Job Found:");
	                    System.out.println(title + " | " + company + " | " + experience + " | " + posted);
	                    System.out.println("--------------------------------------------------");
	                }

	            } catch (Exception e) {
	                // skip if any element missing
	                continue;
	            }
	        }

	        driver.quit();
	    }
	}

	


