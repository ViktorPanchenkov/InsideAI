package DataProviders;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.DataProvider;

public interface ScenariosDataProvider {


    String randomScenarioName = "RandomName" + RandomStringUtils.randomAlphanumeric(5);
    String randomScenarioName1 = "RandomName1" + RandomStringUtils.randomAlphanumeric(5);

    String randomScenarioName2 = "RandomName" + RandomStringUtils.randomAlphanumeric(5);

    String randomScenarioName3 = "RandomName" + RandomStringUtils.randomAlphanumeric(5);

    String randomScenarioName4 = "RandomName" + RandomStringUtils.randomAlphanumeric(5);

    @DataProvider(name = "RandomScenarioNameDataProvider")
    public static Object[][] GetNames() {
        Object[][] Names= {{randomScenarioName}};
        return Names;
    }
    @DataProvider(name = "RandomScenarioNameDataProvider1")
    public static Object[][] GetNames1() {
        Object[][] Names= {{randomScenarioName1}};
        return Names;
    }
    @DataProvider(name = "RandomScenarioNameDataProvider2")
    public static Object[][] GetNames2() {
        Object[][] Names= {{randomScenarioName2}};
        return Names;
    }
    @DataProvider(name = "RandomScenarioNameDataProvider3")
    public static Object[][] GetNames3() {
        Object[][] Names= {{randomScenarioName3}};
        return Names;
    }
}
