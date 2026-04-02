package pageObject;



	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class ButtonPage {
	    WebDriver driver;
	    Actions actions;
	    @FindBy(id = "doubleClickBtn")
	    WebElement doubleClickBtn;
	    @FindBy(id = "rightClickBtn")
	    WebElement rightClickBtn;
	    @FindBy(xpath = "//button[text()='Click Me']")
	    WebElement dynamicClickBtn;
	    @FindBy(id = "doubleClickMessage")
	    WebElement doubleClickMessage;
	    @FindBy(id = "rightClickMessage")
	    WebElement rightClickMessage;
	    @FindBy(id = "dynamicClickMessage")
	    WebElement dynamicClickMessage;

	    public ButtonPage(WebDriver driver) {
	        this.driver = driver;
	        this.actions = new Actions(driver);
	        PageFactory.initElements(driver, this);
	    }

	    public void performDoubleClick() {
	        actions.doubleClick(doubleClickBtn).perform();
	    }

	    public void performRightClick() {
	        actions.contextClick(rightClickBtn).perform();
	    }

	    public void performDynamicClick() {
	        dynamicClickBtn.click();
	    }

	    public String  getDoubleClickMessage(String doubleclick) {
	       String result=  doubleClickMessage.getText();
	       return result;
	    }

	    public String getRightClickMessage(String rightclick) {
	       String result= rightClickMessage.getText();
	       return result;
	    }

	    public String getDynamicClickMessage(String getdynamicclick) {
	       String result= dynamicClickMessage.getText();
	       return result;
	    }
	}

	
	

