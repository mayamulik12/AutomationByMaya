package testBase;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

import pageObject.FramePage;

	public class FrameTest {
	    WebDriver driver;
	    FramePage framesPage;

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.get("https://demoqa.com/frames");
	        framesPage = new FramePage(driver);
	    }

	    @Test
	    public void testFrameText() {
	    	
	        String text1 = framesPage.getTextFromFrameOne();
	        System.out.println("Frame 1 text: " + text1);
	        Assert.assertEquals(text1, "This is a sample page");

	        String text2 = framesPage.getTextFromFrameTwo();
	        System.out.println("Frame 2 text: " + text2);
	        Assert.assertEquals(text2, "This is a sample page");
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


