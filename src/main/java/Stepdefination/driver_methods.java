package Stepdefination;

import org.openqa.selenium.edge.EdgeDriver;

public class driver_methods {
	public static void main(String [] args) throws InterruptedException {
		 launch_facebook();
	}

	
	static void launch_facebook() throws InterruptedException
	{
		//configure webdriver
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Supriya\\supriyacorejava\\automation_testing\\driverresources1\\msedgedriver.exe");
		System.out.println("chromedriver configured!!");
		//initialization of edge driver
		EdgeDriver driver=new EdgeDriver();
		System.out.println("initialize edge deriver");
		
		driver.get("https://www.facebook.com/");
		System.out.println("fb launch");  
//		driver.quit();
		driver.manage().window().maximize();
		System.out.println("window maximize");
		System.out.println("Title:"+driver.getTitle());
		System.out.println("Current Url"+driver.getCurrentUrl());
		driver.navigate().to("https://chatgpt.com/");
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		
		driver.navigate().back();
		driver.quit();
	}
}
