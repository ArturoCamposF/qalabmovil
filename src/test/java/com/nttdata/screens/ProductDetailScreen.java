package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProductDetailScreen extends PageObject {

    private final By plusButton =
            By.id("com.saucelabs.mydemoapp.android:id/plusIV");
    private final By addToCartButton =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    private final By unitCounter =
            By.id("com.saucelabs.mydemoapp.android:id/noTV");

    // ── Espera que la pantalla de detalle cargue ──────────────
    private void waitForDetailScreen() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {}
    }

    // ── Scroll hasta botones con fallback ────────────────────
    private void scrollToCartButton() {
        waitForDetailScreen();
        try {
            getDriver().findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))" +
                                    ".scrollIntoView(new UiSelector()" +
                                    ".resourceId(\"com.saucelabs.mydemoapp.android:id/cartBt\"))"
                    )
            );
        } catch (Exception e) {
            // Si el scroll falla intenta swipe manual
            int height = getDriver().manage().window().getSize().height;
            int width  = getDriver().manage().window().getSize().width;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO,
                    PointerInput.Origin.viewport(),
                    width / 2, (int)(height * 0.7)));
            swipe.addAction(finger.createPointerDown(
                    PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(800),
                    PointerInput.Origin.viewport(),
                    width / 2, (int)(height * 0.3)));
            swipe.addAction(finger.createPointerUp(
                    PointerInput.MouseButton.LEFT.asArg()));

            ((Interactive) getDriver()).perform(List.of(swipe));
        }
    }

    // ── Agregar unidades ──────────────────────────────────────
    public void addUnits(int units) {
        scrollToCartButton();
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        for (int i = 1; i < units; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(plusButton));
            getDriver().findElement(plusButton).click();
        }
    }

    // ── Click en Add to Cart ──────────────────────────────────
    public void clickAddToCart() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        getDriver().findElement(addToCartButton).click();
    }

    // ── Obtener contador ──────────────────────────────────────
    public String getUnitCount() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(unitCounter));
        return getDriver().findElement(unitCounter).getText();
    }
}