package Tests;

import DataProviders.LoginDataProvider;
import Listeners.RetryTests;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends TestBase implements LoginDataProvider {


    @Story("Login")
    @Severity(SeverityLevel.CRITICAL)
    @Test(dataProvider = "ValidUserEmailAndPasswordDataProvider",retryAnalyzer = RetryTests.class)
    public void login(String userName, String password) throws InterruptedException {
        loginPage.enterEmail(userName)
                .clickOnNextButton()
                .enterPassword(password)
                .clickOnNextButton();
        Thread.sleep(6000);
        loginPage.clickOnNextButton()
                .selectInsideRetailerB();

        Assert.assertTrue(loginPage.isIntelligentAssortmentsScreenOpened());

    }
}
