package DemoInfilcon;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{
//    private By careerMenu = By.linkText("a[href='/career/']");
//    @FindBy(xpath = "//a[contains(text(),'Careers')]")
//    private WebElement careerMenu;

    @FindBy(linkText = "Careers")
    private WebElement careerMenu;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void openWebsite(){
        driver.get("https://www.tenforce.com/");
    }

    public void goToCareer(){
        click(careerMenu);
    }
}
