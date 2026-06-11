package com.amira.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver){
        this.driver = driver;
    }

    public void addProducts(){

        driver.findElement(
                By.id("add-to-cart-sauce-labs-backpack"))
                .click();

        driver.findElement(
                By.id("add-to-cart-sauce-labs-bike-light"))
                .click();
    }

    public void openCart(){

        driver.findElement(
                By.className("shopping_cart_link"))
                .click();
    }
}