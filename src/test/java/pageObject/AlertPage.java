	package pageObject;
	import org.openqa.selenium.Alert;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import java.time.Duration;

	public class AlertPage {
	    WebDriver driver;
	    WebDriverWait wait;

	    @FindBy(id = "alertButton")
	    WebElement simpleAlertBtn;
	    @FindBy(id = "timerAlertButton")
	    WebElement timerAlertBtn;
	    @FindBy(id = "confirmButton")
	    WebElement confirmAlertBtn;
	    @FindBy(id = "promtButton")
	    WebElement promptAlertBtn;

	    public AlertPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        PageFactory.initElements(driver, this);
	    }

	    public void clickSimpleAlert() { simpleAlertBtn.click(); }
	    public void clickTimerAlert() { timerAlertBtn.click(); }
	    public void clickConfirmAlert() { confirmAlertBtn.click(); }
	    public void clickPromptAlert() { promptAlertBtn.click(); }

	    public String handleAlert(boolean accept, String textToSend) {
	        wait.until(ExpectedConditions.alertIsPresent());
	        Alert alert = driver.switchTo().alert();
	        String alertText = alert.getText();
	        
	        if (textToSend != null) {
	            alert.sendKeys(textToSend); 
	        }
	        
	        if (accept) {
	            alert.accept(); 
	        } else {
	            alert.dismiss(); 
	        }
	        return alertText;
	    }
	}

	
	

