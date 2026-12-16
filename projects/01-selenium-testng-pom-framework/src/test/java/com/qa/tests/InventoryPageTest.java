package com.qa.tests;

import com.qa.pages.InventoryPage;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryPageTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

//        InventoryPage inventoryPage = new InventoryPage(driver);
          inventoryPage = new InventoryPage(driver);
    }


    @Test(priority = 1)
    public void verifyProductsPage() {
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertEquals(inventoryPage.getProductCount(), 6);
    }

    @Test(priority = 2)
    public void verifyAddAndRemoveItem() {
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.removeBackpackFromCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "0");


        inventoryPage.addBikeLightBtnToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.removeBikeLightBtnFromCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "0");

        inventoryPage.addBoltTshirtToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.removeBoltTshirtFromCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "0");

        inventoryPage.addFleeceJacketToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.removeFleeceJacketFromCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "0");

    }
}
