package com.amira.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    public void checkoutWithoutZip(){

        driver.findElement(By.id("checkout")).click();

        driver.findElement(By.id("first-name"))
                .sendKeys("Amira");

        driver.findElement(By.id("last-name"))
                .sendKeys("Abid");

        driver.findElement(By.id("continue"))
                .click();
    }

    public String getError(){

        return driver.findElement(By.cssSelector("h3"))
                .getText();
    }

    public void enterZip(){

        driver.findElement(By.id("postal-code"))
                .sendKeys("54000");

        driver.findElement(By.id("continue"))
                .click();
    }

    public String getTitle(){

        return driver.findElement(By.className("title"))
                .getText();
    }
}