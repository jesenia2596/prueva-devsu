package stepdefinitions;

import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import tasks.AddProduct;


public class BuyItemStepDefinitions {


    @When("agrega un producto al carrito")
    public void agrega_un_producto_al_carrito() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        AddProduct.toCart()
                );
    }


}

