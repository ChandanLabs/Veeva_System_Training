package com.qa.pages;


import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    // 1. Locators for the Cart Page
    private By cartItemName   = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");
    private By removeButton   = By.id("remove-sauce-labs-backpack");

    // 2. Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // 3. Get the name of the item inside the cart
    public String getCartItemName() {
        return getText(cartItemName);
    }

    // 4. Click Checkout to move to CheckOutStepOnePage
    public CheckOutStepOnePage clickCheckout() {
        click(checkoutButton);
        return new CheckOutStepOnePage(driver);
    }

}
