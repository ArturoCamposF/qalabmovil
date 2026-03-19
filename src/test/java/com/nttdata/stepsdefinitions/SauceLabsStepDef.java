package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsCatalogSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class SauceLabsStepDef {

    @Steps
    SauceLabsCatalogSteps sauceLabsCatalogSteps;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicaciónDeSauceLabs() {

    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {

        sauceLabsCatalogSteps.validateGalleryLoaded();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUNIDADESDelSiguienteProducto(int unidades, String producto) {

        sauceLabsCatalogSteps.selectProduct(producto);
        sauceLabsCatalogSteps.addUnitsAndAddToCart(unidades);
        sauceLabsCatalogSteps.goToCart();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {

        sauceLabsCatalogSteps.validateCartUpdated(1);
    }
}
