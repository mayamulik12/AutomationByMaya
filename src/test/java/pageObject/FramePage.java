package pageObject;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class FramePage {
	    private WebDriver driver;

	    private By frame1 = By.id("frame1");
	    private By frame2 = By.id("frame2");
	    private By sampleHeading = By.id("sampleHeading");

	    public FramePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public String getTextFromFrameOne() {
	        driver.switchTo().frame(driver.findElement(frame1));
	        String text = driver.findElement(sampleHeading).getText();
	        driver.switchTo().defaultContent();
	        return text;
	    }

	    public String getTextFromFrameTwo() {
	        driver.switchTo().frame(driver.findElement(frame2));
	        String text = driver.findElement(sampleHeading).getText();
	        driver.switchTo().defaultContent();
	        return text;
	    }
	}

