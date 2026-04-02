package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
	WebDriver driver;
	
	public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
	
}
    public void tearDown() {
 	   if (driver != null) {
 		   driver.quit();
 	   		}
    	}
	
	
}
