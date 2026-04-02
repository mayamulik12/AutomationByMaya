package testBase;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Assert;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;
	import pageObject.ButtonPage;
	public class ButtonTest {
	    WebDriver driver;
	    ButtonPage buttonPage;

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/buttons");
	        buttonPage = new ButtonPage(driver);
	    }
	    @Test
	    public void testButtonActions() {
	        buttonPage.performDoubleClick();
	        Assert.assertEquals(buttonPage.getDoubleClickMessage("String doubleclick"), "You have done a double click");
	        buttonPage.performRightClick();
	        Assert.assertEquals(buttonPage.getRightClickMessage("String getrightclick"), "You have done a right click");
	        buttonPage.performDynamicClick();
	        Assert.assertEquals(buttonPage.getDynamicClickMessage("String getdynamicclick"), "You have done a dynamic click");
	    }
	    @AfterMethod
	    public void tearDown() {
	            driver.quit();
	        }
	}

