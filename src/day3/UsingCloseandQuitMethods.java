package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCloseandQuitMethods {

	public static void main(String[] args) throws InterruptedException {

		
		//launch the browser
		
				WebDriver driver = new ChromeDriver();
				
				
				//maxmize the window 
				
				driver.manage().window().maximize();
				
				//navigate to the application
				
				driver.get("https://www.shoppersstack.com/products_page/35");
                  Thread.sleep(5000);

                  //identify the compare button and click on it
                  driver.findElement(By.id("compare")).click();
                  Thread.sleep(3000);
                  
                  //close the browser
                  //driver.close
                  
                  driver.quit();
		
		
		
	}

}
