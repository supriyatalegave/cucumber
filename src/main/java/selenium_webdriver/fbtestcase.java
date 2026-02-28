package selenium_webdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class fbtestcase {

	void invalid_login() {
		System.setProperty("webdriver.edge.driver","C:\\Users\\Supriya\\supriyacorejava\\automation_testing\\driverresources1\\msedgedriver.exe");
	EdgeDriver driver=new EdgeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	//findelement by id
	driver.findElement(By.id("_R_1h6kqsqppb6amH1_")).sendKeys("supriya@gmail");
	driver.findElement(By.id("_R_1hmkqsqppb6amH1_")).sendKeys("sup1234");
	driver.findElement(By.id("0")).click();
}
public static void main(String[] args) {
	fbtestcase obj=new fbtestcase();
	obj.invalid_login();
}
}
