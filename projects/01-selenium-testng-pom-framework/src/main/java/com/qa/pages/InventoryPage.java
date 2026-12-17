package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    // 1. Locators for elements on the Inventory Page
    private By pageTitle          = By.className("title");
    private By allProductNames    = By.className("inventory_item_name");
    private By addBackpackBtn     = By.id("add-to-cart-sauce-labs-backpack");
    private By removeBackpackBtn  = By.id("remove-sauce-labs-backpack");
    private By cartBadge          = By.className("shopping_cart_badge");
    private By cartIcon           = By.className("shopping_cart_link");

    // 2. Constructor
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // 3. Get the "Products" heading text
    public String getPageTitle() {
        return getText(pageTitle);
    }

    // 4. Count how many products are displayed on the page
    public int getProductCount() {
        return driver.findElements(allProductNames).size();
    }

    public void addBackpackToCart() {
        click(addBackpackBtn);
    }

    public void removeBackpackFromCart() {
        click(removeBackpackBtn);
    }

    public String getCartBadgeCount() {
        if (!driver.findElements(cartBadge).isEmpty()) {
            return getText(cartBadge);
        }
        return "0";
    }

    // 8. Click the cart icon to go to CartPage
    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }
}
