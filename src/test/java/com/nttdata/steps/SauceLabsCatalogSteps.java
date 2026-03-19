package com.nttdata.steps;

import com.nttdata.screens.CartScreen;
import com.nttdata.screens.ProductDetailScreen;
import com.nttdata.screens.SauceCatalogScreen;
import net.thucydides.core.annotations.Step;




public class SauceLabsCatalogSteps {

    SauceCatalogScreen catalogScreen;
    ProductDetailScreen productDetailScreen;
    CartScreen cartScreen;

    @Step("Valido que la galería de productos cargue correctamente")
    public void validateGalleryLoaded() {
        boolean loaded = catalogScreen.isGalleryLoaded();
        assert loaded : "La galería de productos no cargó correctamente";
    }

    @Step("Selecciono el producto: {0}")
    public void selectProduct(String productName) {
        catalogScreen.selectProductByName(productName);
    }

    @Step("Agrego {0} unidades del producto")
    public void addUnitsAndAddToCart(int units) {
        productDetailScreen.addUnits(units);
        productDetailScreen.clickAddToCart();
    }

    @Step("Navego al carrito")
    public void goToCart() {
        catalogScreen.goToCart();
    }

    @Step("Valido que el carrito se actualizó con {0} items")
    public void validateCartUpdated(int expectedUnits) {
        String totalText = cartScreen.getTotalItemsText();
        assert totalText.contains(String.valueOf(expectedUnits))
                : "Carrito no muestra " + expectedUnits + " items. Encontrado: " + totalText;
    }

    @Step("Valido que el producto {0} está en el carrito")
    public void validateProductInCart(String productName) {
        String nameInCart = cartScreen.getProductNameInCart();
        assert nameInCart.equalsIgnoreCase(productName)
                : "Producto en carrito incorrecto. Esperado: " + productName + " - Encontrado: " + nameInCart;
    }
}
