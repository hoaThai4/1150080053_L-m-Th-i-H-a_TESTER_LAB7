package dtm.tests;

import dtm.TestConfig;
import dtm.base.BaseTest;
import dtm.data.DangNhapData;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_DangNhapTest extends BaseTest {

    @Test(dataProvider = "dangNhap", dataProviderClass = DangNhapData.class, groups = { "smoke" })
    public void dangNhap_DataProvider(String username, String password, boolean expectSuccess) {
        LoginPage loginPage = new LoginPage(getDriver()).open(TestConfig.BASE_URL);
        loginPage.login(username, password);

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        if (expectSuccess) {
            Assert.assertTrue(inventoryPage.isAt(), "Expected login success but inventory page not loaded");
        } else {
            Assert.assertTrue(loginPage.isErrorVisible(), "Expected login failure but error not visible");
        }
    }
}
