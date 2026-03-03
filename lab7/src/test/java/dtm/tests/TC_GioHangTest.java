package dtm.tests;

import dtm.TestConfig;
import dtm.base.BaseTest;
import dtm.data.GioHangData;
import dtm.pages.CartPage;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_GioHangTest extends BaseTest {

    @Test(dataProvider = "gioHang", dataProviderClass = GioHangData.class, groups = { "smoke" })
    public void gioHang_ThemSanPham(String[] itemNames) {
        LoginPage loginPage = new LoginPage(getDriver()).open(TestConfig.BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        Assert.assertTrue(inventoryPage.isAt(), "Login failed: inventory page not loaded");

        for (String itemName : itemNames) {
            inventoryPage.addToCartByName(itemName);
        }
        Assert.assertEquals(inventoryPage.getCartCount(), itemNames.length, "Cart badge count mismatch");

        inventoryPage.openCart();
        CartPage cartPage = new CartPage(getDriver());
        for (String itemName : itemNames) {
            Assert.assertTrue(cartPage.containsItem(itemName), "Cart missing item: " + itemName);
        }
    }
}
