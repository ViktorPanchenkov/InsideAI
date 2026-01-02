package DataProviders;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.DataProvider;

public interface AllocationsDataProvider {


    String invalidSearchData = "dfgdgdfgfdg" + RandomStringUtils.randomAlphanumeric(5);

    @DataProvider(name = "InvalidSearchDataProvider")
    public static Object[][] invalidSearchData() {
        Object[][] InvalidData= {{invalidSearchData}};
        return InvalidData;
    }
}
