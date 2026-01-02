package DataProviders;

import org.testng.annotations.DataProvider;

public interface LoginDataProvider {

    @DataProvider(name = "ValidUserEmailAndPasswordDataProvider")
    public static Object[][] GetValidCreds() {
        Object[][] ValidLoginAndPass = {{"viktor@insite.ai", "Evgeny123"}};
        return ValidLoginAndPass;
    }
}
