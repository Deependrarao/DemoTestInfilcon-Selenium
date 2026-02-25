package DemoInfilcon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ArticalPage extends BasePage {

    public ArticalPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void scrollArticle() {
        scrollPage();
    }

    public CareerPage goBack() {
        driver.navigate().back();
        driver.navigate().back();
        return new CareerPage(driver);
    }

}
