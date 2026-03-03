package dtm.tests;

import dtm.TestConfig;
import dtm.base.BaseTest;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_TimKiemTest extends BaseTest {

    @Test
    public void timKiem_TODO() {
        // TODO: app mẫu Saucedemo không có ô search.
        // Nếu đề bài của bạn có chức năng tìm kiếm, hãy tạo page object + assert theo
        // hệ thống đó.
        LoginPage loginPage = new LoginPage(getDriver()).open(TestConfig.BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        Assert.assertTrue(inventoryPage.isAt(), "Inventory page not loaded");
    }
}
