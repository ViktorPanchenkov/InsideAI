package Tests;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class TestBase {
    BasePage basePage;
    LoginPage loginPage;
    ListOfAssortmentsPage listOfAssortmentsPage;

    ScenariosPage scenariosPage;

    AllocationsPage allocationsPage;
    WebDriver webDriver;
    static WebDriverWait wait;

    @BeforeMethod
    public void SetUp(){

        WebDriverManager.chromedriver().setup();
       webDriver = new ChromeDriver();
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
       webDriver.manage().window().maximize();
       webDriver.get("https://ia.dev2.azure.insite.ai/#/welcome");


       //Set Up Pages
        basePage = new BasePage(webDriver);
        loginPage =  new LoginPage(webDriver);
        listOfAssortmentsPage = new ListOfAssortmentsPage(webDriver);
        scenariosPage = new ScenariosPage(webDriver);
        allocationsPage = new AllocationsPage(webDriver);




    }
}
