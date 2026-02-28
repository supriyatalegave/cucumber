package Stepdefination;

import org.openqa.selenium.edge.EdgeDriver;

public class first_script {

    public static void main(String[] args) {

        // Configure WebDriver
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\Supriya\\supriyacorejava\\automation_testing\\driverresources1\\msedgedriver.exe");
        System.out.println("Configured the WebDriver");

        // Initialize EdgeDriver
        EdgeDriver driver = new EdgeDriver();
        System.out.println("Initialized EdgeDriver");

        // Open website (example)
        driver.get("https://www.fortunecloudindia.com/");

        // Close browser
        driver.quit();
    }
}
