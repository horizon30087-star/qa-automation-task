package com.amira.tests;

import com.amira.pages.CheckoutPage;
import com.amira.pages.LoginPage;
import com.amira.pages.ProductsPage;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.*;

public class CheckoutTest {

    WebDriver driver;

    LoginPage loginPage;
    ProductsPage productsPage;
    CheckoutPage checkoutPage;

    @BeforeMethod
    public void setup(){

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Test
    public void checkoutFlow() throws Exception {

        loginPage.login(
                "standard_user",
                "secret_sauce");

        productsPage.addProducts();

        productsPage.openCart();

        checkoutPage.checkoutWithoutZip();

        Assert.assertEquals(
                checkoutPage.getError(),
                "Error: Postal Code is required"
        );

        checkoutPage.enterZip();

        Thread.sleep(2000);

        Assert.assertEquals(
                checkoutPage.getTitle(),
                "Checkout: Overview"
        );
    }

    @AfterMethod
    public void tearDown(){

        driver.quit();
    }
}