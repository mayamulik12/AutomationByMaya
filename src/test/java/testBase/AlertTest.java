package testBase;


	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.*;
	import pageObject.AlertPage;

	public class AlertTest {
	    WebDriver driver;
	    AlertPage alertsPage;

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/alerts");
	        alertsPage = new AlertPage(driver);
	    }

	    @Test
	    public void testSimpleAlert() {
	        alertsPage.clickSimpleAlert();
	        String text = alertsPage.handleAlert(true, null);
	        Assert.assertEquals(text, "You clicked a button");
	    }
	    
	    public void testTimerAlert() {
	        alertsPage.clickTimerAlert();
	        String text = alertsPage.handleAlert(true, null);
	        Assert.assertEquals(text, "This alert appeared after 5 seconds");
	    }
	    
	    public void testPromptAlert() {
	        alertsPage.clickPromptAlert();
	        alertsPage.handleAlert(true, "Selenium User");
	    }
	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) driver.quit();
	    }
	}
