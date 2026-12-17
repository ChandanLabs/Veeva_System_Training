package com.qa.pages;

import com.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    // 1. Locators for elements on the Inventory Page
     By pageTitle = By.className("title");
     By allProductNames = By.className("inventory_item_name");

     By addBackpackBtn = By.id("add-to-cart-sauce-labs-backpack");
     By addBikeLightBtn = By.id("add-to-cart-sauce-labs-bike-light");
     By addBoltTshirt = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
     By addFleeceJacket = By.id("add-to-cart-sauce-labs-fleece-jacket");
     By addLabOnesie = By.id("add-to-cart-sauce-labs-onesie");


     By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
     By removeBikeLightBtn = By.id("remove-sauce-labs-bike-light");
     By removeBoltTshirt = By.id("remove-sauce-labs-bolt-t-shirt");
     By removeFleeceJacket = By.id("remove-sauce-labs-fleece-jacket");
     By removeLabOnesie = By.id("remove-sauce-labs-onesie");

     By cartBadge = By.className("shopping_cart_badge");
     By cartIcon = By.className("shopping_cart_link");

    // 2. Constructor
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // 3. Get the "Products" heading text
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return driver.findElements(allProductNames).size();
    }

    public void addBackpackToCart() {
        click(addBackpackBtn);
    }

    public void removeBackpackFromCart() {
        click(removeBackpackBtn);
    }

    public void addBikeLightBtnToCart() {
        click(addBikeLightBtn);
    }

    public void removeBikeLightBtnFromCart() {
        click(removeBikeLightBtn);
    }

    public void addBoltTshirtToCart() {
        click(addBoltTshirt);
    }

    public void removeBoltTshirtFromCart() {
        click(removeBoltTshirt);
    }

    public void addFleeceJacketToCart() {
        click(addFleeceJacket);
    }

    public void removeFleeceJacketFromCart() {
        click(removeFleeceJacket);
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
