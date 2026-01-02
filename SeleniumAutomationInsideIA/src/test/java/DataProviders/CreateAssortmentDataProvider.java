package DataProviders;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.DataProvider;

public interface CreateAssortmentDataProvider {


    //This is data providers where we can keep a test data
    // Data provider name can be used in tests to connect test with data provider


    String RandomAssortmentName = "RandomName" + RandomStringUtils.randomAlphanumeric(5);
    String RandomAssortmentName2 = "RandomName2" + RandomStringUtils.randomAlphanumeric(5);
    String RandomAssortmentName3 = "RandomName3" + RandomStringUtils.randomAlphanumeric(5);
    String RandomAssortmentName4 = "RandomName4" + RandomStringUtils.randomAlphanumeric(5);
    String LessThan5SymbolName = RandomStringUtils.randomAlphanumeric(3);

    @DataProvider(name = "RandomNameDataProvider1")
    public static Object[][] GetNames() {
        Object[][] Names= {{RandomAssortmentName}};
        return Names;
    }
    @DataProvider(name = "RandomNameDataProvider2")
    public static Object[][] GetNames2() {
        Object[][] Names= {{RandomAssortmentName2}};
        return Names;
    }
    @DataProvider(name = "RandomNameDataProvider3")
    public static Object[][] GetNames3() {
        Object[][] Names= {{RandomAssortmentName3}};
        return Names;
    }
    @DataProvider(name = "RandomNameDataProvider4")
    public static Object[][] GetNames4() {
        Object[][] Names= {{RandomAssortmentName4}};
        return Names;
    }

    @DataProvider(name = "LessThan5SybolsNameDataProvider")
    public static Object[][] GetLessThan5Names() {
        Object[][] wrongNames= {{LessThan5SymbolName}};
        return wrongNames;
    }
}
