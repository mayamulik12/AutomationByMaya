package testBase;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObject.TextBoxPage;
import utilities.JsonReader;;

public class TextBoxTest {
    WebDriver driver;
    TextBoxPage textBoxPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/text-box");
        textBoxPage = new TextBoxPage(driver);
        textBoxPage.removeAdvertise();
    }
    @DataProvider(name = "textBoxData")
    public Object[][] testData() throws Exception {
       Object[][] result=JsonReader.getJsonData("src/test/resources/testData.json", "userRegistration");
       return result;
    }
        @Test(dataProvider ="textBoxData")
        public void validateTextBoxForm(Map<String, String> data) {
            TextBoxPage textBoxPage = new TextBoxPage(driver);
      
            textBoxPage.fillForm(data.get("fullName"), data.get("email"), 
            data.get("currentAddress"), data.get("permanentAddress"));
        }
           @AfterMethod
           public void tearDown() {
        	   if (driver != null) {
        		   driver.quit();
        }
    }
}
