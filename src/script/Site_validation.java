package script;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.openqa.selenium.WebDriver;


public class Site_validation {
	
	static WebDriver driver;
	
	public static void sv() throws IOException {
		
		URL u = new URL("https://www.google.com/");
		
		HttpURLConnection c = (HttpURLConnection) u.openConnection();
		
		int code = c.getResponseCode();
		System.out.println("The response code for this site is :" +code);
		
		String name = c.getResponseMessage();
		System.out.println("The response message for this site is :" +name);
		
		if(name.equals("OK")) {
			System.out.println("Website Running Successfully");
		}
		
		else {
			System.out.println("Invalid Website");
		}	
		
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		sv();
	}

}
