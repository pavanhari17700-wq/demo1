package day3;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigateMethod {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		
		//launch the browser
		
		WebDriver driver = new ChromeDriver();
		
		
		//maxmize the window 
		
		driver.manage().window().maximize();
		
		//navigate to the application
		
		driver.get("https://www.facebook.com/");

	//identify forget password link and click on it
	
	driver.findElement(By.linkText("Forgotten password?")).click();
	Thread.sleep(3000);
	
	
	//navigate back to previous webpage 
	
	driver.navigate().back();
	Thread.sleep(3000);

	
	//navigate  to next  webpage 
	
	driver.navigate().forward();
	Thread.sleep(3000);

//REFRESH THE WEBPAGE 
	driver.navigate().refresh();
	
	//navigate to an application
	
	driver.navigate().to("https://www.flipkart.com/");
	Thread.sleep(3000);
	
	

	//navigate to an application url<<class>>
	
	driver.navigate().to(new URL("https://www.amazon.com/"));
	Thread.sleep(3000);
	
	 
	//close the browser
	
	driver.close();
	
	
	}
}


