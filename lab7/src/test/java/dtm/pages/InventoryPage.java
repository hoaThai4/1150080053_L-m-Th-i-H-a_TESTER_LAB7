package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    // TODO: cập nhật locator theo hệ thống
    private final By inventoryContainer = By.id("inventory_container");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAt() {
        return !driver.findElements(inventoryContainer).isEmpty();
    }

    public void addToCartByName(String itemName) {
        By addButton = By.xpath("//div[@class='inventory_item_name' and normalize-space(text())='" + itemName
                + "']/ancestor::div[@class='inventory_item']//button");
        driver.findElement(addButton).click();
    }

    public int getCartCount() {
        if (driver.findElements(cartBadge).isEmpty()) {
            return 0;
        }
        return Integer.parseInt(driver.findElement(cartBadge).getText().trim());
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }
}
