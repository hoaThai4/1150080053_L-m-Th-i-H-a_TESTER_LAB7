package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CartPage {
    private final WebDriver driver;

    // TODO: cập nhật locator theo hệ thống
    private final By cartItems = By.cssSelector(".cart_item .inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getItemNames() {
        return driver.findElements(cartItems).stream().map(e -> e.getText().trim()).toList();
    }

    public boolean containsItem(String itemName) {
        return getItemNames().stream().anyMatch(n -> n.equalsIgnoreCase(itemName));
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
