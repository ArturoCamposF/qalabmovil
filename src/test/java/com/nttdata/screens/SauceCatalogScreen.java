package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SauceCatalogScreen extends PageObject {

    // ── Locators galería ──────────────────────────────────────
    private final By productImages =
            By.id("com.saucelabs.mydemoapp.android:id/productIV");
    private final By productTitles =
            By.id("com.saucelabs.mydemoapp.android:id/titleTV");
    private final By productPrices =
            By.id("com.saucelabs.mydemoapp.android:id/priceTV");
    private final By cartIcon =
            By.id("com.saucelabs.mydemoapp.android:id/cartIV");

    // ── Validar carga de galería ──────────────────────────────
    public boolean isGalleryLoaded() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productImages));
        List<WebElement> products = getDriver().findElements(productTitles);
        return products.size() > 0;
    }

    // ── Buscar y tocar producto por nombre ───────────────────
    public void selectProductByName(String productName) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));

        List<WebElement> titles = getDriver().findElements(productTitles);
        for (WebElement title : titles) {
            if (title.getText().equalsIgnoreCase(productName)) {
                title.click();
                return;
            }
        }
        throw new RuntimeException("Producto no encontrado en galería: " + productName);
    }

    // ── Ir al carrito ─────────────────────────────────────────
    public void goToCart() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        getDriver().findElement(cartIcon).click();
    }
}