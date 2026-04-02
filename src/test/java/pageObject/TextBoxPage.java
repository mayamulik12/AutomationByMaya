package pageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TextBoxPage {	
    WebDriver driver;
    WebDriverWait wait;
    private By fullName = By.id("userName");
    private By email = By.id("userEmail");
    private By currentAddress = By.id("currentAddress");
    private By permanentAddress = By.id("permanentAddress");
    
    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	}
    
    public void removeAdvertise()
    {
		 JavascriptExecutor js = (JavascriptExecutor) this.driver;
	     js.executeScript("var ad = document.querySelector('img[alt=\"Advertisement\"]');" +
	                      "if(ad) { ad.remove(); }");
	     js.executeScript("var footerAd = document.getElementById('fixedban');" +
	                      "if(footerAd) { footerAd.remove(); }");
	     js.executeScript("var ads = document.getElementsByClassName('adsbygoogle');" +
	                      "while (ads.length > 0) { ads[0].remove(); }");
 	}
    public void enterFullName(String name) {
        driver.findElement(fullName).sendKeys(name);
    }

    public void enterEmail(String userEmail) {
        driver.findElement(email).sendKeys(userEmail);
    }

    public void enterCurrentAddress(String address) {
        driver.findElement(currentAddress).sendKeys(address);
    }

    public void enterPermanentAddress(String address) {
        driver.findElement(permanentAddress).sendKeys(address);
    }

        public void fillForm(String name,String email,String address,String address1 ){
        	this.enterFullName(name);
        	this.enterEmail(email);
        	this.enterCurrentAddress(address);
        	this.enterPermanentAddress(address1);
        }
  
    public void verifyDisplayDetails(String name,String email,String address,String address1) {

    }
}