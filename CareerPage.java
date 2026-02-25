package DemoInfilcon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CareerPage extends BasePage{
    // Life at Tenforce section link
    @FindBy(css = "a[href='#people']")
    private WebElement lifeAtTenForceSection;

    // Intern article link
    @FindBy(xpath = "//a[contains(@href,'life-of-two-interns')]")
    private WebElement internArticle;

    // Job openings text
    @FindBy(xpath = "//a[contains(@class,'career-block')]")
    private WebElement jobOpeningsText;

    // Job opening anchor
    @FindBy(css = "a[href='#job']")
    private WebElement jobOpening;

    public CareerPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void openLifeAtTenforce(){
        click(lifeAtTenForceSection);
    }

    public void openInternArticle(){
        click(internArticle);
    }

    public void openJobOpening(){
        click(jobOpening);
    }

    public boolean verifyJobOpeningText(){
        return getText(jobOpeningsText).contains("Feel free to send your CV to job");
    }
}
