package DemoInfilcon;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TenforceTest {
    WebDriver driver;
    HomePage homePage;
    CareerPage careerPage;
    ArticalPage articlePage;


    @BeforeClass
    public void setup(){

        driver = DriverFactory.getDriver();

        homePage = new HomePage(driver);
        careerPage = new CareerPage(driver);
        articlePage = new ArticalPage(driver);
    }

    @Test(priority = 1)
    public void openWebsiteTest() {
        homePage.openWebsite();
        String actualTitle = driver.getTitle();
        String expectedTitle = "EHS Software for Safety, Compliance & Operational Risk | TenForce";
        Assert.assertTrue(actualTitle.equalsIgnoreCase(expectedTitle), "Website not opened correctly. Expected: " + expectedTitle + " but found: " + actualTitle);        System.out.println("Title: " + driver.getTitle());
        System.out.println("Title: " + actualTitle);
    }

    @Test(priority = 2, dependsOnMethods = "openWebsiteTest")
    public void goToCareerPageTest() {
        homePage.goToCareer();
        //String actualUrl = driver.getCurrentUrl();
        String actualTitle = driver.getTitle();

       // Assert.assertTrue(actualUrl.toLowerCase().contains("career"), "Career page URL validation failed. Actual URL: " + actualUrl);
        Assert.assertTrue(actualTitle.contains("Сareer | TENFORCE"), "Career page title validation failed. Actual Title: " + actualTitle);
        System.out.println("Career Page Title: " + actualTitle);
    }
    @Test(priority = 3, dependsOnMethods = "goToCareerPageTest")
    public void openLifeAtTenForceSectionTest() {
        careerPage.openLifeAtTenforce();
        String actualTitle = driver.getTitle();

        Assert.assertTrue(actualTitle.contains("Сareer | TENFORCE"), "Career page title validation failed. Actual Title: " + actualTitle);
        System.out.println("Career Page Title: " + actualTitle);

    }

    @Test(priority = 4, dependsOnMethods = "openLifeAtTenForceSectionTest")
    public void openInternArticleTest() {
        careerPage.openInternArticle();
        String actualTitle = driver.getTitle();
        String expectedTitle = "Life of two interns | TENFORCE";

        Assert.assertTrue(actualTitle.equalsIgnoreCase(expectedTitle), "Intern article title validation failed. Expected: " + expectedTitle + " but found: " + actualTitle);
        System.out.println("Intern Article Title: " + actualTitle);
    }

    @Test(priority = 5, dependsOnMethods = "openInternArticleTest")
    public void scrollArticleTest() {
        articlePage.scrollArticle();
    }

    @Test(priority = 6, dependsOnMethods = "scrollArticleTest")
    public void verifyJobOpeningTextTest() {
        careerPage = articlePage.goBack();
        careerPage.openJobOpening();
        Assert.assertTrue(careerPage.verifyJobOpeningText(), "Job opening text not found");
    }

    @AfterClass
    public void tearDown(){
        DriverFactory.quitDriver();
    }
}
