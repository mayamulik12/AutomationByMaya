
	package pageObject;
    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;

    public class CheckBoxPage {
        WebDriver driver;

        By expandAllBtn = By.xpath("//button[@aria-label='Expand all']");
        By homeCheckbox = By.xpath("//label[@for='tree-node-home']//span[@class='rct-checkbox']");
        By resultText = By.id("result");

        public CheckBoxPage(WebDriver driver) {
            this.driver = driver;
        }

        public void expandAll() {
            driver.findElement(expandAllBtn).click();
        }
        public void checkHome() {
            driver.findElement(homeCheckbox).click();
        }
        public String getResult() {
            return driver.findElement(resultText).getText();
        }
    }


