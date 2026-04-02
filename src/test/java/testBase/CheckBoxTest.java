package testBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObject.CheckBoxPage;
import org.testng.Assert;


public class CheckBoxTest {
    WebDriver driver;
   CheckBoxPage checkboxPage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com");
        checkboxPage = new CheckBoxPage(driver);
    }

    @Test
    public void testHomeCheckbox() {
        checkboxPage.expandAll();
        checkboxPage.checkHome();
        
        String actualResult = checkboxPage.getResult();
        Assert.assertTrue(actualResult.contains("you have selected :"), "Result text not found!");
        Assert.assertTrue(actualResult.contains("home"), "Home was not selected!");
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
