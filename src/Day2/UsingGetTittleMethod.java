package Day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetTittleMethod {

	public static void main(String[] args) throws InterruptedException {
		
		
		//Launch the browser
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		
		//Navigate to the application
		
		driver.get("https://www.facebook.com/");
		
		//fetch the tittle of the webpage 
		
		String tittle = driver.getTitle();
		System.out.println(tittle);
		
		
		
		
		
	}

}
