package dtm.tests;

import dtm.TestConfig;
import dtm.base.BaseTest;
import dtm.pages.CartPage;
import dtm.pages.CheckoutPage;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_CheckoutTest extends BaseTest {

    @Test(groups = { "smoke" })
    public void checkout_ThanhCong() {
        LoginPage loginPage = new LoginPage(getDriver()).open(TestConfig.BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        Assert.assertTrue(inventoryPage.isAt(), "Login failed: inventory page not loaded");

        inventoryPage.addToCartByName("Sauce Labs Backpack");
        inventoryPage.openCart();

        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.containsItem("Sauce Labs Backpack"), "Cart missing expected item");
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillInformation("Huynh", "Kom", "700000");
        checkoutPage.finish();

        Assert.assertTrue(checkoutPage.isComplete(), "Checkout did not complete successfully");
    }
}
