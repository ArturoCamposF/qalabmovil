package com.nttdata.screens;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartScreen extends PageObject {

    // ── Locators carrito ──────────────────────────────────────
    private final By productNameInCart =
            By.id("com.saucelabs.mydemoapp.android:id/titleTV");
    private final By totalItemsLabel =
            By.id("com.saucelabs.mydemoapp.android:id/itemsTV");
    private final By cartBadge =
            By.id("com.saucelabs.mydemoapp.android:id/cartTV");

    // ── Obtener nombre del producto en carrito ────────────────
    public String getProductNameInCart() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productNameInCart));
        return getDriver().findElement(productNameInCart).getText();
    }

    // ── Obtener texto total items ─────────────────────────────
    public String getTotalItemsText() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(totalItemsLabel));
        return getDriver().findElement(totalItemsLabel).getText();
    }

    // ── Obtener badge del carrito ─────────────────────────────
    public String getCartBadge() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
        return getDriver().findElement(cartBadge).getText();
    }
}