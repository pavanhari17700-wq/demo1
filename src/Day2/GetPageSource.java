package Day2;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GetPageSource {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		
		WebDriver driver = new EdgeDriver();
		Thread.sleep(2000);
		
		//Navigate to the application
		
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);

		//fetch the source code
		
		String sc = driver.getPageSource();
		System.out.println(sc);
		
		}

}
