package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCurrentUrlMethod {

	public static void main(String[] args) throws InterruptedException {

		//Launch the browser
		
				WebDriver driver = new ChromeDriver();
				Thread.sleep(2000);
				
				//Navigate to the application
				
				driver.get("https://www.instagram.com/");
				Thread.sleep(2000);

				
				//Identify forget password button and click on it
				driver.findElement(By.xpath("//span[text()='Forgot password?']")).click();
							Thread.sleep(2000);

				
							//fetch the url of webpage 
							
				String url = driver.getCurrentUrl();
				System.out.println(url);
				
				
				
				
		
	}

}
