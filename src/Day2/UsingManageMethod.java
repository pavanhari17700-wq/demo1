package Day2;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingManageMethod {

	public static void main(String[] args) throws InterruptedException {
		
		
		//Launch the browser
		
				WebDriver driver = new ChromeDriver();
				Thread.sleep(8000);
				
				
				
				//maximize the window
				
			//	driver.manage().window().maximize();
				
				//Navigate to appln
				
				driver.get("https://www.instagram.com/");
               
				
				
				Thread.sleep(5000);
				//minimize the window
				
			//	driver.manage().window().minimize();
				
				//fullscreen
				
			//	driver.manage().window().fullscreen();
				
				//fetch the size of the window
				
				Dimension size = driver.manage().window().getSize();
				System.out.println("Size of the window : "+size);
				System.out.println("Width : "+size.getWidth());
				System.out.println("height : "+size.getHeight());
				
				
				//fetch position of window 
				
				Point position = driver.manage().window().getPosition();
				System.out.println("Position of window :  " + position);
				
				
				//comment of full screen,maximize,mininimize
				
				System.out.println("Xaxis : " + position.getX());
				System.out.println("Yaxis : " + position.getY());
				
				
				
				//SET SIZE OF THE WINDOW 
				Dimension dim = new Dimension(500,700);
				driver.manage().window().setSize(dim);
				
				
				//fetch the size after resizing the window 
				System.out.println(driver.manage().window().getSize());
				
				
				
				//set the position of the window 
				Point p = new Point(200,300);
				driver.manage().window().setPosition(p);
				
				
				//fetch the  position after resetting 
				
				System.out.println(driver.manage().window().getPosition());
				
	}

}








/*
 
 Why you set 500 × 700 but got 515 × 702
Dimension dim = new Dimension(500,700);
driver.manage().window().setSize(dim);
System.out.println(driver.manage().window().getSize());
🔍 Actual reason

setSize(500,700) sets the outer browser window size

getSize() returns the outer window size including:

Window borders

Title bar

Scrollbars

OS window frame

Different OS + Chrome versions add extra pixels.

Example
Component	Extra Pixels
Left & right border	~15 px
Top title bar	~2 px
Bottom border	~? px

So internally Chrome adjusts:

Requested size: 500 × 700
Actual size:    515 × 702

That’s why you see 515 width and 702 height.

✅ Important Interview Point

Selenium controls the outer browser window, not just the web page content.
 
 
*/













